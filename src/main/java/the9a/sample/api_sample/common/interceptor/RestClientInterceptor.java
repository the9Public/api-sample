package the9a.sample.api_sample.common.interceptor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import the9UtilPack.JsonMapperUtil;
import the9UtilPack.LogUtil;
import the9a.sample.api_sample.common.component.BufferingClientHttpResponseWrapper;
import the9a.sample.api_sample.common.mapper.AkcLoggingMapper;
import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingDataDTO;
import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingReqDTO;
import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingResDTO;

@Component
@Slf4j
public class RestClientInterceptor implements ClientHttpRequestInterceptor {

	@Autowired
	AkcLoggingMapper loggingMapper;

	/**
	 * LOGGING!!
	 * 
	 * @throws IOException
	 */
	@Override
	public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
			throws IOException {

		AkcLoggingDataDTO dataDto = new AkcLoggingDataDTO();

		try {
			// ===== REQUEST =====
			String requestBody = new String(body, StandardCharsets.UTF_8);
			log.debug("requestBody : {}", requestBody);

			Map<String, Object> attrMap = request.getAttributes();
			String bizrNo = (String) attrMap.get("bizrNo"), loginId = (String) attrMap.get("loginId"),
					reqOption = (String) attrMap.get("reqOption");
			Long jobNo = loggingMapper.getJobNo();
			String URIPath = request.getURI().getPath();

			AkcLoggingReqDTO reqDto = AkcLoggingReqDTO.builder()//
					.jobNo(jobNo)//
					.bizrNo(bizrNo)//
					.reqOpt(reqOption)//
					.apiId(StringUtils.right(URIPath, 100))//
					.loginId(loginId)//
					.build();

			dataDto = AkcLoggingDataDTO.builder()//
					.jobNo(jobNo)//
					.bizrNo(bizrNo)//
					.reqData(requestBody.getBytes(StandardCharsets.UTF_8)).build();

			Map<String, Object> bodyMap = StringUtils.isBlank(requestBody) ? new HashMap<String, Object>()
					: JsonMapperUtil.objectToMap(requestBody);

			// 있을때만 인입시킴..
			{

				if (bodyMap.containsKey("startDate")) {
					reqDto.setFrDt((String) bodyMap.get("startDate"));
				}

				if (bodyMap.containsKey("endDate")) {
					reqDto.setToDt((String) bodyMap.get("endDate"));
				}

			}

			// REQ HIST LOGGING
			loggingMapper.insertReqHist(reqDto);

			ClientHttpResponse response;

			response = execution.execute(request, body);

			// ===== RESPONSE =====
			byte[] responseBody = response.getBody().readAllBytes();
			String responseBodyStr = new String(responseBody, StandardCharsets.UTF_8);
			String resStatusCode = StringUtils.left(response.getStatusCode().toString(), 3);

			dataDto.setResData(responseBodyStr.getBytes(StandardCharsets.UTF_8));

			AkcLoggingResDTO resDto = AkcLoggingResDTO.builder()//
					.jobNo(jobNo)//
					.bizrNo(bizrNo)//
					.status(resStatusCode)//
					.loginId(loginId)//
					.build();

			Map<String, Object> resBodyMap = JsonMapperUtil.jsonToMapFailEmpty(responseBodyStr);

			// 있을때만 인입시킴..
			{

				if (bodyMap.containsKey("timestamp")) {
					resDto.setTimestamp((String) resBodyMap.get("timestamp"));
				}

			}

			// RES HIST LOGGING
			loggingMapper.insertResHist(resDto);

			log.debug("\n[REQ]{}:{}{}\n{}\n[RES]{}\n{}", request.getMethod(), URIPath,
					StringUtils.defaultIfEmpty(request.getURI().getQuery(), ""), requestBody, resStatusCode,
					responseBodyStr);

			return new BufferingClientHttpResponseWrapper(response, responseBody);
		} catch (Exception e) {
			dataDto.setConExcptYn("Y");
			HashMap<String, Object> exceptionJsonMap = new HashMap<>();
			exceptionJsonMap.put("msg", e.getMessage());
			exceptionJsonMap.put("cause", e.getCause());
			exceptionJsonMap.put("exception", e.toString());
			exceptionJsonMap.put("stacktrace", LogUtil.getStackTraceString(e.getStackTrace()));

			String exceptionInfoJsonString = JsonMapperUtil.toJsonStringFailEmpty(exceptionJsonMap);
			dataDto.setConExcptData(exceptionInfoJsonString.getBytes(StandardCharsets.UTF_8));

			throw e;
		} finally {
			// DATA HIST LOGGING
			loggingMapper.insertDataHist(dataDto);

			if (dataDto.getReqData() != null && dataDto.getReqData().length > 0)
				loggingMapper.updReqData(dataDto);

			if (dataDto.getConExcptData() != null && dataDto.getConExcptData().length > 0)
				loggingMapper.updConExcptData(dataDto);

			if (dataDto.getResData() != null && dataDto.getResData().length > 0)
				loggingMapper.updResData(dataDto);
		}

	}

}

package the9a.sample.api_sample.common.component;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.model.request.AkcDefaultRequestDTO;
import the9a.sample.api_sample.common.model.request.AkcDefaultRequestInterface;
import the9a.sample.api_sample.common.model.request.AkcFrToRequestDTO;
import the9a.sample.api_sample.common.model.request.AkcPageRequestDTO;
import the9a.sample.api_sample.model.commonItem.AkcCommonItemInterface;
import the9a.sample.api_sample.v1.model.AkcCommonResponseDTO;


@Component
@Slf4j
public class RestClientUtil {

	@Value ( "${service.akc.service-code}" )
	private String serviceCode;
	@Autowired
	@Qualifier ( "ORGClient" )
	RestClient ORGClient;

	/**
	 * <pre>
	 *	Service code Filler
	 * </pre>
	 * 
	 * @param param : serviceCodeFilling target
	 */
	private AkcDefaultRequestInterface ORGServiceCodeFiller(AkcDefaultRequestInterface param) {

		param.setService(serviceCode);
		return param;

	}

	/**
	 * <pre>
	 *	사업자번호 필러
	 * </pre>
	 * 
	 * @param  param
	 * @param  bizrNo
	 * @return        :
	 */
	public < T extends AkcDefaultRequestDTO > T fillBizrNo(T param, String bizrNo) {

		if ( param == null )
			throw new ServiceException(ErrorCodes.SYSTEM_GENERIC_FAILED, bizrNo);

		param.setBusinessNo(bizrNo);
		return param;

	}

	/**
	 * <pre>
	 *	사업자번호 필러
	 * </pre>
	 * 
	 * @param  bizrNo
	 * @return        :
	 */
	public AkcDefaultRequestDTO fillBizrNo(String bizrNo) {

		return fillBizrNo(new AkcDefaultRequestDTO(), bizrNo);

	}

	/**
	 * 
	 * <pre>
	 *	사업자번호 + 가맹번호 필러
	 * </pre>
	 *
	 * @param  <T>    : AkcDefaultRequestDTO 상속체
	 * @param  param  : AkcDefaultRequestDTO 상속체
	 * @param  bizrNo : 사업자번호
	 * @param  memNo  : 가맹점번호
	 * @return        : 처리된 정보
	 */
	public < T extends AkcDefaultRequestDTO > T fillBizrNoWithMemNo(T param, String bizrNo, String memNo) {

		if ( param == null )
			throw new ServiceException(ErrorCodes.SYSTEM_GENERIC_FAILED, bizrNo);

		param.setBusinessNo(bizrNo);
		param.setMemNo(memNo);
		return param;

	}

	/**
	 * 
	 * <pre>
	 *	사업자번호 + 가맹번호 필러
	 * </pre>
	 *
	 * @param  bizrNo
	 * @param  memNo
	 * @return
	 */
	public AkcDefaultRequestDTO fillBizrNoWithMemNo(String bizrNo, String memNo) {

		return fillBizrNoWithMemNo(new AkcDefaultRequestDTO(), bizrNo, memNo);

	}

	/**
	 * <pre>
	 *	from to pageNo 필러
	 * </pre>
	 * 
	 * @param  param
	 * @param  bizrNo
	 * @param  memNo
	 * @param  frDt
	 * @param  toDt
	 * @return
	 */
	public < T extends AkcFrToRequestDTO > T fillFrTo(T param, String bizrNo, String memNo, String frDt, String toDt) {

		if ( param == null )
			throw new ServiceException(ErrorCodes.SYSTEM_GENERIC_FAILED, bizrNo);

		fillBizrNoWithMemNo(param, bizrNo, memNo);
		param.setStartDate(frDt);
		param.setEndDate(toDt);

		return param;

	}

	/**
	 * <pre>
	 *	from to pageNo 필러
	 * </pre>
	 * 
	 * @param  param
	 * @param  bizrNo
	 * @param  memNo
	 * @param  frDt
	 * @param  toDt
	 * @return
	 */
	public AkcFrToRequestDTO fillFrTo(String bizrNo, String memNo, String frDt, String toDt) {

		return fillFrTo(new AkcFrToRequestDTO(), bizrNo, memNo, frDt, toDt);

	}

	/**
	 * <pre>
	 *	ORG API POST 전송
	 * </pre>
	 * 
	 * @param  <T>
	 * @param  path
	 * @param  bizrNo
	 * @param  loginId
	 * @param  reqOption
	 * @param  bodyData
	 * @param  responseType
	 * @return
	 */
	public < T > T post(
		String path, String bizrNo, String loginId, EnumReqOption reqOption, AkcDefaultRequestInterface bodyData, ParameterizedTypeReference<T> responseType
	) {

		AkcDefaultRequestInterface fillData = ORGServiceCodeFiller(bodyData);

		return ORGClient.post().uri(path)
			//
			.contentType(MediaType.APPLICATION_JSON)
			//
			.attribute("bizrNo", bizrNo)//
			.attribute("loginId", loginId)//
			.attribute("reqOption", reqOption.getValue())//
			// _,_ ==> request,response
			.body(fillData).retrieve().onStatus(HttpStatusCode::isError, (_, _) -> {
				throw new ServiceException(ErrorCodes.ORG_HTTP_CONNECTION_FAILED_GENERAL, bizrNo);
			}).body(responseType);

	}

	/**
	 * <pre>
	 *	자동 페이징 처리
	 * </pre>
	 * 
	 * @param  <T>
	 * @param  <Q>
	 * @param  path
	 * @param  bizrNo
	 * @param  loginId
	 * @param  reqOption
	 * @param  bodyData
	 * @param  responseType
	 * @return
	 */
	public < T extends AkcCommonItemInterface > AkcCommonResponseDTO<T> postAutoPaging(
		String path, String bizrNo, String loginId, EnumReqOption reqOption, AkcPageRequestDTO bodyData, // AkcPageRequestDTO를 상속받은 어떤 타입이든 허용
		ParameterizedTypeReference<AkcCommonResponseDTO<T>> responseType
	) {

		List<T> allItems = new ArrayList<>();

		int pageNum = 1;
		int totalPage = 1;

		String fastestTimestamp = null;
		Integer maxStatus = null;

		AkcCommonResponseDTO<T> baseResponse = null;

		do {
			bodyData.setPageNum(pageNum);

			AkcCommonResponseDTO<T> response = post(path, bizrNo, loginId, reqOption, bodyData, responseType);

			if ( response == null ) {
				break;
			}

			// 최초 응답 기준값 세팅
			if ( baseResponse == null ) {
				baseResponse = response;
				totalPage = response.getTotalPage();
			}

			// timestamp : 가장 빠른 값
			if ( response.getTimestamp() != null ) {

				if ( fastestTimestamp == null || response.getTimestamp().compareTo(fastestTimestamp) < 0 ) {
					fastestTimestamp = response.getTimestamp();
				}

			}

			// status : 가장 큰 값
			if ( response.getStatus() != null ) {

				if ( maxStatus == null || response.getStatus() > maxStatus ) {
					maxStatus = response.getStatus();
				}

			}

			// items 누적
			if ( response.getItems() != null && !response.getItems().isEmpty() ) {
				allItems.addAll(response.getItems());
			}

			pageNum++ ;
		} while ( pageNum <= totalPage );

		// 최종 응답 재구성
		baseResponse.setItems(allItems);
		baseResponse.setItemsSize(0);
		baseResponse.setPageNum(0);
		baseResponse.setTimestamp(fastestTimestamp);
		baseResponse.setStatus(maxStatus);

		return baseResponse;

	}

	/**
	 * <pre>
	 *	자동 FrTo + Paging 처리
	 * </pre>
	 * 
	 * @param  <T>
	 * @param  path
	 * @param  bizrNo
	 * @param  loginId
	 * @param  reqOption
	 * @param  bodyData
	 * @param  responseType
	 * @return
	 */
	public < T extends AkcCommonItemInterface > AkcCommonResponseDTO<T> postAutoFrTo(
		String path, String bizrNo, String loginId, EnumReqOption reqOption, AkcFrToRequestDTO bodyData, ParameterizedTypeReference<AkcCommonResponseDTO<T>> responseType
	) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

		LocalDate startDate = LocalDate.parse(bodyData.getStartDate(), formatter);
		LocalDate endDate = LocalDate.parse(bodyData.getEndDate(), formatter);

		if ( startDate.isAfter(endDate) ) {
			LocalDate tmp = startDate;
			startDate = endDate;
			endDate = tmp;
		}

		LocalDate cursor = startDate;

		List<T> allItems = new ArrayList<>();

		String fastestTimestamp = null;
		Integer maxStatus = null;

		AkcCommonResponseDTO<T> baseResponse = null;

		while ( !cursor.isAfter(endDate) ) {
			YearMonth ym = YearMonth.from(cursor);

			LocalDate monthStart = ym.atDay(1);
			LocalDate monthEnd = ym.atEndOfMonth();

			LocalDate rangeStart = cursor.isAfter(monthStart) ? cursor : monthStart;
			LocalDate rangeEnd = endDate.isBefore(monthEnd) ? endDate : monthEnd;

			// 요청 DTO 날짜 세팅
			bodyData.setStartDate(rangeStart.format(formatter));
			bodyData.setEndDate(rangeEnd.format(formatter));
			bodyData.setPageNum(1);

			// 월 단위 + 페이징 자동 조회
			AkcCommonResponseDTO<T> response = postAutoPaging(path, bizrNo, loginId, reqOption, bodyData, responseType);

			if ( response != null ) {

				if ( baseResponse == null ) {
					baseResponse = response;
				}

				// timestamp : 가장 빠른 값
				if ( response.getTimestamp() != null ) {

					if ( fastestTimestamp == null || response.getTimestamp().compareTo(fastestTimestamp) < 0 ) {
						fastestTimestamp = response.getTimestamp();
					}

				}

				// status : 가장 큰 값
				if ( response.getStatus() != null ) {

					if ( maxStatus == null || response.getStatus() > maxStatus ) {
						maxStatus = response.getStatus();
					}

				}

				if ( response.getItems() != null && !response.getItems().isEmpty() ) {
					allItems.addAll(response.getItems());
				}

			}

			// 다음 달로 이동
			cursor = ym.plusMonths(1).atDay(1);
		}

		if ( baseResponse == null ) {
			return null;
		}

		// 최종 응답 재조합
		baseResponse.setItems(allItems);
		baseResponse.setItemsSize(allItems.size());
		baseResponse.setPageNum(0);
		baseResponse.setTimestamp(fastestTimestamp);
		baseResponse.setStatus(maxStatus);

		return baseResponse;

	}

}

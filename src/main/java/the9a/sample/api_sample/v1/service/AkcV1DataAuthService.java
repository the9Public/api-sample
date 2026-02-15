package the9a.sample.api_sample.v1.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import lombok.extern.slf4j.Slf4j;
import the9UtilPack.JsonMapperUtil;
import the9a.sample.api_sample.common.annotaion.DefaultSuccessResponse;
import the9a.sample.api_sample.common.component.AkcOrgTotConverter;
import the9a.sample.api_sample.common.component.CodeCacher;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.mapper.AkcDataAuthMapper;
import the9a.sample.api_sample.common.mapper.AkcMemInfoMapper;
import the9a.sample.api_sample.common.model.AkcFrToApiRequestDTO;
import the9a.sample.api_sample.common.model.AkcOrgCodeMapDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoDTO;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;
import the9a.sample.api_sample.common.model.table.AkcOrgDTO;
import the9a.sample.api_sample.common.model.table.AkcOrgTotDTO;
import the9a.sample.api_sample.common.service.AkcBatchExecutorInterface;
import the9a.sample.api_sample.model.commonItem.AkcAuthDSumResponseItemDTO;
import the9a.sample.api_sample.model.commonItem.AkcAuthResponseItemDTO;

@Slf4j
@Service
public class AkcV1DataAuthService implements AkcBatchExecutorInterface {

	@Autowired
	AksV1ORGConnector ORGConn;
	@Autowired
	AkcV1AgreeService agreeService;
	@Autowired
	CodeCacher codeCacher;
	@Autowired
	SqlSessionFactory sqlSessionFactory;
	@Autowired
	AkcOrgTotConverter converter;
	@Autowired
	AkcMemInfoMapper memInfoMapper;

	/**
	 * <pre>
	 *	건별 승인내역 처리
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	public DefaultResponseDTO auth(AkcFrToApiRequestDTO data, EnumReqOption reqOption) {

		return auth(data, reqOption, null);

	}

	/**
	 * <pre>
	 *	건별 승인내역 처리
	 * </pre>
	 * 
	 * @param data         : 요청데이터
	 * @param reqOption    : 요청유형
	 * @param userInfoList : 배치용 , 로그인 아이디와 시작기간을 가진 객체 : 하나의 사업자 번호에 다중 ID 인경우
	 * @return
	 */
	@DefaultSuccessResponse
	@Transactional
	private DefaultResponseDTO auth(AkcFrToApiRequestDTO data, EnumReqOption reqOption,
			List<AkcUserInfoDTO> userInfoList) {

		int batchFlushSize = 500;

		String bizrNo = data.getBizrNo();
		String loginId = agreeService.validAgreeAndGetLoginId(data, reqOption);

		try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {

			for (String memNo : memInfoMapper.getMemNo(bizrNo)) {
				List<AkcAuthResponseItemDTO> res = ORGConn
						.auth(loginId, reqOption, bizrNo, memNo, data.getStartDate(), data.getEndDate()).getItems();

				if (res.isEmpty())
					throw new ServiceException(ErrorCodes.SUCCESS_WITH_EMPTY_DATA, bizrNo);

				AkcDataAuthMapper dataAuthMapper = sqlSession.getMapper(AkcDataAuthMapper.class);

				for (int i = 0; i < res.size(); i++) {
					AkcAuthResponseItemDTO resItem = res.get(i);

					AkcOrgCodeMapDTO codeData = codeCacher.getCodeMapByOrgCd(resItem.getCardCo());

					AkcOrgDTO bkdnItem = new AkcOrgDTO().from(loginId, codeData.getFinOrgCd(), resItem);

					if (userInfoList != null && !userInfoList.isEmpty()) {

						for (AkcUserInfoDTO userInfo : userInfoList) {

							if (bkdnItem.getTrxDt().compareTo(userInfo.getScrDt()) > -1) {
								bkdnItem.setLoginId(userInfo.getLoginId());
								dataAuthMapper.insOrgBkdn(bkdnItem);
							}

						}

					} else {
						dataAuthMapper.insOrgBkdn(bkdnItem);
					}

					if (i > 0 && i % batchFlushSize == 0) {
						sqlSession.flushStatements();
					}

				}

				sqlSession.flushStatements();
			}

		} catch (ServiceException e) {
			throw e;
		} catch (Exception e) {
			log.error("{}", bizrNo, e);
			throw new ServiceException(ErrorCodes.SQL_GENERAL_EXCEPTION, bizrNo);
		}

		return null;

	}

	/**
	 * <pre>
	 * 	일별 승인내역 처리
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	public DefaultResponseDTO authDSum(AkcFrToApiRequestDTO data, EnumReqOption reqOption) {

		return authDSum(data, reqOption, null);

	}

	/**
	 * <pre>
	 * 	일별 승인내역 처리
	 * </pre>
	 * 
	 * @param data         : 요청데이터
	 * @param reqOption    : 요청유형
	 * @param userInfoList : 배치용 , 로그인 아이디와 시작기간을 가진 객체 : 하나의 사업자 번호에 다중 ID 인경우
	 * @return
	 */
	@DefaultSuccessResponse
	@Transactional
	private DefaultResponseDTO authDSum(AkcFrToApiRequestDTO data, EnumReqOption reqOption,
			List<AkcUserInfoDTO> userInfoList) {

		int batchFlushSize = 500;

		String bizrNo = data.getBizrNo();
		String loginId = agreeService.validAgreeAndGetLoginId(data, reqOption);

		try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {

			for (String memNo : memInfoMapper.getMemNo(bizrNo)) {
				List<AkcAuthDSumResponseItemDTO> res = ORGConn
						.authdsum(loginId, reqOption, bizrNo, memNo, data.getStartDate(), data.getEndDate()).getItems();

				if (res.isEmpty())
					throw new ServiceException(ErrorCodes.SUCCESS_WITH_EMPTY_DATA, bizrNo);

				// Summarize
				List<AkcOrgTotDTO> list = converter.convert(loginId, res);

				AkcDataAuthMapper dataAuthMapper = sqlSession.getMapper(AkcDataAuthMapper.class);

				for (int i = 0; i < list.size(); i++) {
					AkcOrgTotDTO bkdnTotItem = list.get(i);

					if (userInfoList != null && !userInfoList.isEmpty()) {

						for (AkcUserInfoDTO userInfo : userInfoList) {

							if (bkdnTotItem.getTrxDt().compareTo(userInfo.getScrDt()) > -1) {
								bkdnTotItem.setLoginId(userInfo.getLoginId());
								dataAuthMapper.insOrgTotBkdn(bkdnTotItem);
							}

						}

					} else {
						dataAuthMapper.insOrgTotBkdn(bkdnTotItem);
					}

					if (i > 0 && i % batchFlushSize == 0) {
						sqlSession.flushStatements();
					}

				}

				sqlSession.flushStatements();
			}

		} catch (ServiceException e) {
			throw e;
		} catch (Exception e) {
			log.error("{}", bizrNo, e);
			throw new ServiceException(ErrorCodes.SQL_GENERAL_EXCEPTION, bizrNo);
		}

		return null;

	}

	@Autowired
	RestClient restClient;
	@Value("${service.akc.easyshop.uri}")
	private String easyshopURI;

	@SuppressWarnings("unchecked")
	@Override
	public boolean batchExecute(AkcFrToApiRequestDTO item, List<AkcUserInfoDTO> userInfoList) {

		try {
			this.auth(item, EnumReqOption.ON_BATCH, userInfoList);
			this.authDSum(item, EnumReqOption.ON_BATCH, userInfoList);
		} catch (ServiceException e) {

			switch (e.getCodeData()) {
			case SUCCESS_WITH_EMPTY_DATA:
				return false;
			default:
				throw e;
			}

		}

		/// EASYSHOP 진자동 호출
		String result = restClient.get().uri(easyshopURI + "/app/api/{srcOrg}", Constants.SRC_ORG).retrieve()
				.body(String.class);

		Map<String, Object> bodyMap = (Map<String, Object>) JsonMapperUtil.jsonToMapFailEmpty(result).get("Body");

		if (bodyMap == null || !"0000".equals(bodyMap.get("errCd"))) {
			log.error("RegistCall Error : {}", result);
		}

		return true;

	}

}

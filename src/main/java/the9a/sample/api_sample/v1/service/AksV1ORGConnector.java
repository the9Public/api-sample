package the9a.sample.api_sample.v1.service;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.component.RestClientUtil;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.model.request.AkcDefaultRequestInterface;
import the9a.sample.api_sample.common.model.request.AkcPageRequestDTO;
import the9a.sample.api_sample.common.util.ResultReadyStatusSupport;
import the9a.sample.api_sample.common.util.ResultReadyStatusSupport.READY_TARGET;
import the9a.sample.api_sample.model.commonItem.AkcAuthDSumResponseItemDTO;
import the9a.sample.api_sample.model.commonItem.AkcAuthResponseItemDTO;
import the9a.sample.api_sample.model.commonItem.AkcMerInfoResponseItemDTO;
import the9a.sample.api_sample.model.commonItem.AkcSOME2ResponseItemDTO;
import the9a.sample.api_sample.model.commonItem.AkcSOME3ResponseItemDTO;
import the9a.sample.api_sample.v1.model.AkcAgreeResponseDTO;
import the9a.sample.api_sample.v1.model.AkcCommonResponseDTO;
import the9a.sample.api_sample.v1.model.AkcDisagreeResponseDTO;
import the9a.sample.api_sample.v1.model.AkcResultResponseDTO;

@Slf4j
@Service
public class AksV1ORGConnector {

	@Autowired
	@Qualifier("ORGClient")
	RestClient ORGClient;
	@Autowired
	RestClientUtil util;
	private final static String OAUTH2_URI = "platform/oauth2/";

	/**
	 * <pre>
	 *	동의 호출
	 * </pre>
	 * 
	 * @param bizrNo
	 * @param loginId
	 * @param reqOption
	 * @return
	 */
	public final AkcAgreeResponseDTO agree(String bizrNo, String loginId, EnumReqOption reqOption) {

		return util.post(OAUTH2_URI + "agree", bizrNo, loginId, reqOption, util.fillBizrNo(bizrNo),
				new ParameterizedTypeReference<AkcAgreeResponseDTO>() {
				});

	}

	/**
	 * <pre>
	 *	동의 철회
	 * </pre>
	 * 
	 * @param bizrNo
	 * @param loginId
	 * @param reqOption
	 * @return
	 */
	public final AkcDisagreeResponseDTO disagree(String bizrNo, String loginId, EnumReqOption reqOption) {

		return util.post(OAUTH2_URI + "disagree", bizrNo, loginId, reqOption, util.fillBizrNo(bizrNo),
				new ParameterizedTypeReference<AkcDisagreeResponseDTO>() {
				});

	}

	/**
	 * <pre>
	 * 승인내역 조회
	 * </pre>
	 * 
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo
	 * @param memNo
	 * @param frDt
	 * @param toDt
	 * @return
	 */
	public final AkcCommonResponseDTO<AkcAuthResponseItemDTO> auth(String loginId, EnumReqOption reqOption,
			String bizrNo, String memNo, String frDt, String toDt) {

		if (ResultReadyStatusSupport.READY_AUTH.compareAndSet(false, true)) {

			if (ResultReadyStatusSupport.resultReadyStatusExchange(result(loginId, reqOption, bizrNo, toDt),
					READY_TARGET.AUTH)) {
				throw new ServiceException(ErrorCodes.NOT_READY_AUTH, bizrNo);
			}

		}

		return util.postAutoFrTo(OAUTH2_URI + "auth/page", bizrNo, loginId, reqOption,
				util.fillFrTo(bizrNo, memNo, frDt, toDt),
				new ParameterizedTypeReference<AkcCommonResponseDTO<AkcAuthResponseItemDTO>>() {
				});

	}

	/**
	 * <pre>
	 * 승인 일집계내역 조회
	 * </pre>
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo
	 * @param memNo
	 * @param frDt
	 * @param toDt
	 * @return
	 */
	public final AkcCommonResponseDTO<AkcAuthDSumResponseItemDTO> authdsum(String loginId, EnumReqOption reqOption,
			String bizrNo, String memNo, String frDt, String toDt) {

		if (ResultReadyStatusSupport.READY_AUTH.compareAndSet(false, true)) {

			if (ResultReadyStatusSupport.resultReadyStatusExchange(result(loginId, reqOption, bizrNo, toDt),
					READY_TARGET.AUTH)) {
				throw new ServiceException(ErrorCodes.NOT_READY_AUTH, bizrNo);
			}

		}

		return util.postAutoFrTo(OAUTH2_URI + "auth/dsum/page", bizrNo, loginId, reqOption,
				util.fillFrTo(bizrNo, memNo, frDt, toDt),
				new ParameterizedTypeReference<AkcCommonResponseDTO<AkcAuthDSumResponseItemDTO>>() {
				});

	}

	/**
	 * <pre>
	 * SOME2 조회
	 * </pre>
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo
	 * @param memNo
	 * @param frDt
	 * @param toDt
	 * @return
	 */
	public final AkcCommonResponseDTO<AkcSOME2ResponseItemDTO> SOME2(String loginId, EnumReqOption reqOption,
			String bizrNo, String memNo, String frDt, String toDt) {

		if (ResultReadyStatusSupport.READY_SOME2.compareAndSet(false, true)) {

			if (ResultReadyStatusSupport.resultReadyStatusExchange(result(loginId, reqOption, bizrNo, toDt),
					READY_TARGET.SOME2)) {
				throw new ServiceException(ErrorCodes.NOT_READY_SOME2, bizrNo);
			}

		}

		return util.postAutoFrTo(OAUTH2_URI + "SOME2/page", bizrNo, loginId, reqOption,
				util.fillFrTo(bizrNo, memNo, frDt, toDt),
				new ParameterizedTypeReference<AkcCommonResponseDTO<AkcSOME2ResponseItemDTO>>() {
				});

	}

	/**
	 * <pre>
	 * SOME3 조회
	 * </pre>
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo
	 * @param memNo
	 * @param frDt
	 * @param toDt
	 * @return
	 */
	public final AkcCommonResponseDTO<AkcSOME3ResponseItemDTO> SOME3(String loginId, EnumReqOption reqOption,
			String bizrNo, String memNo, String frDt, String toDt) {

		if (ResultReadyStatusSupport.READY_SOME3.compareAndSet(false, true)) {

			if (ResultReadyStatusSupport.resultReadyStatusExchange(result(loginId, reqOption, bizrNo, toDt),
					READY_TARGET.SOME3)) {
				throw new ServiceException(ErrorCodes.NOT_READY_SOME3, bizrNo);
			}

		}

		return util.postAutoFrTo(OAUTH2_URI + "SOME3/page", bizrNo, loginId, reqOption,
				util.fillFrTo(bizrNo, memNo, frDt, toDt),
				new ParameterizedTypeReference<AkcCommonResponseDTO<AkcSOME3ResponseItemDTO>>() {
				});

	}

	/**
	 * <pre>
	 * 집계완료 내역 조회
	 * </pre>
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo     : 사업자번호
	 * @param searchDate : 검색일자 (yyyyMMdd), null or Empty 일경우 오늘
	 * @return
	 */
	public final AkcResultResponseDTO result(String loginId, EnumReqOption reqOption, String bizrNo,
			String searchDate) {

		String sDt = StringUtils.defaultIfBlank(searchDate, Constants.TODAY_STRING);

		return util.post(OAUTH2_URI + "result/page", bizrNo, loginId, reqOption,

				new AkcDefaultRequestInterface() {

					private String service;
					private String searchDate;

					{
						this.searchDate = sDt;
					}

					@Override
					public void setService(String service) {

						this.service = service;

					}

					@SuppressWarnings("unused")
					public String getService() {

						return service;

					}

					@SuppressWarnings("unused")
					public String getSearchDate() {

						return searchDate;

					}

				}, new ParameterizedTypeReference<AkcResultResponseDTO>() {
				});

	}

	/**
	 * <pre>
	 * 정보조회
	 * </pre>
	 * 
	 * @param loginId
	 * @param reqOption
	 * @param bizrNo
	 * @param pageNo
	 * @return
	 */
	public final AkcCommonResponseDTO<AkcMerInfoResponseItemDTO> merinfo(String loginId, EnumReqOption reqOption,
			String bizrNo) {

		return util.postAutoPaging(OAUTH2_URI + "mer/info/page", bizrNo, loginId, reqOption,
				util.fillBizrNo(new AkcPageRequestDTO(), bizrNo),
				new ParameterizedTypeReference<AkcCommonResponseDTO<AkcMerInfoResponseItemDTO>>() {
				});

	}

}

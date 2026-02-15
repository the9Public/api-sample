package the9a.sample.api_sample.v1.service;

import java.util.List;

import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.annotaion.DefaultSuccessResponse;
import the9a.sample.api_sample.common.component.CodeCacher;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.mapper.AkcDataSOME3Mapper;
import the9a.sample.api_sample.common.mapper.AkcMemInfoMapper;
import the9a.sample.api_sample.common.model.AkcFrToApiRequestDTO;
import the9a.sample.api_sample.common.model.AkcOrgCodeMapDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoDTO;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;
import the9a.sample.api_sample.common.model.table.AkcActOrgSome3DTO;
import the9a.sample.api_sample.common.service.AkcBatchExecutorInterface;
import the9a.sample.api_sample.model.commonItem.AkcSOME3ResponseItemDTO;

@Slf4j
@Service
public class AkcV1DataSOME3Service implements AkcBatchExecutorInterface {

	@Autowired
	AksV1ORGConnector ORGConn;
	@Autowired
	AkcV1AgreeService agreeService;
	@Autowired
	CodeCacher codeCacher;
	@Autowired
	SqlSessionFactory sqlSessionFactory;
	@Autowired
	AkcMemInfoMapper memInfoMapper;

	/**
	 * <pre>
	 *	건별 SOME3 처리
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	public DefaultResponseDTO SOME3(AkcFrToApiRequestDTO data, EnumReqOption reqOption) {

		return SOME3(data, reqOption, null);

	}

	/**
	 * <pre>
	 *	건별 SOME3 처리
	 * </pre>
	 * 
	 * @param data         : 요청데이터
	 * @param reqOption    : 요청유형
	 * @param userInfoList : 배치용 , 로그인 아이디와 시작기간을 가진 객체 : 하나의 사업자 번호에 다중 ID 인경우
	 * @return
	 */
	@DefaultSuccessResponse
	@Transactional
	private DefaultResponseDTO SOME3(AkcFrToApiRequestDTO data, EnumReqOption reqOption,
			List<AkcUserInfoDTO> userInfoList) {

		int batchFlushSize = 500;

		String bizrNo = data.getBizrNo();
		String loginId = agreeService.validAgreeAndGetLoginId(data, reqOption);

		try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {

			for (String memNo : memInfoMapper.getMemNo(bizrNo)) {
				List<AkcSOME3ResponseItemDTO> res = ORGConn
						.SOME3(loginId, reqOption, bizrNo, memNo, data.getStartDate(), data.getEndDate()).getItems();

				if (res.isEmpty())
					throw new ServiceException(ErrorCodes.SUCCESS_WITH_EMPTY_DATA, bizrNo);

				AkcDataSOME3Mapper dataSOME3Mapper = sqlSession.getMapper(AkcDataSOME3Mapper.class);

				for (int i = 0; i < res.size(); i++) {
					AkcSOME3ResponseItemDTO resItem = res.get(i);

					AkcOrgCodeMapDTO cardCode = codeCacher.getCodeMapByOrgCd(resItem.getCardCo());
					AkcOrgCodeMapDTO bankCode = codeCacher.getFinCodeMapByOrgCd(resItem.getStlBankCd());

					AkcActOrgSome3DTO incmItem = new AkcActOrgSome3DTO().from(loginId, cardCode, bankCode, resItem);

					if (userInfoList != null && !userInfoList.isEmpty()) {

						for (AkcUserInfoDTO userInfo : userInfoList) {

							if (incmItem.getPayDt().compareTo(userInfo.getScrDt()) > -1) {
								incmItem.setLoginId(userInfo.getLoginId());
								dataSOME3Mapper.insOrgSome3(incmItem);
							}

						}

					} else {
						dataSOME3Mapper.insOrgSome3(incmItem);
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

	@Override
	public boolean batchExecute(AkcFrToApiRequestDTO item, List<AkcUserInfoDTO> userInfoList) {

		try {
			this.SOME3(item, EnumReqOption.ON_BATCH, userInfoList);
		} catch (ServiceException e) {

			switch (e.getCodeData()) {
			case SUCCESS_WITH_EMPTY_DATA:
				return false;
			default:
				throw e;
			}

		}

		return true;

	}

}

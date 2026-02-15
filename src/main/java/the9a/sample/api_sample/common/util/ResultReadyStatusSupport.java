package the9a.sample.api_sample.common.util;

import java.util.concurrent.atomic.AtomicBoolean;

import the9a.sample.api_sample.v1.model.AkcResultResponseDTO;

public class ResultReadyStatusSupport {

	public static AtomicBoolean READY_AUTH = new AtomicBoolean(false);
	public static AtomicBoolean READY_SOME2 = new AtomicBoolean(false);
	public static AtomicBoolean READY_SOME3 = new AtomicBoolean(false);

	public static enum READY_TARGET {
		AUTH, SOME2, SOME3
	}

	/**
	 * 
	 * <pre>
	 *	집계 결과 준비 상태 교환
	 * </pre>
	 *
	 * @param resultResponse : 거래집계 (result) API 결과
	 * @param target         : 거래대상
	 * @return : true : 준비됨, false : 준비되지 않음
	 */
	public final static Boolean resultReadyStatusExchange(AkcResultResponseDTO resultResponse, READY_TARGET target) {

		READY_AUTH.set("Y".equals(resultResponse.getAuth()));
		READY_SOME2.set("Y".equals(resultResponse.getSOME2()));
		READY_SOME3.set("Y".equals(resultResponse.getSOME3()));

		return switch (target) {
		case AUTH -> READY_AUTH.get();
		case SOME2 -> READY_SOME2.get();
		case SOME3 -> READY_SOME3.get();
		default -> throw new IllegalArgumentException("Unexpected value: " + target);
		};

	}

}

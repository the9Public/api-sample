package the9a.sample.api_sample.common.constant;

public enum EnumReqOption {

	ON_BATCH ( "1"),
	MANUAL ( "2");

	String value;

	private EnumReqOption(String value) {

		this.value = value;

	}

	public String getValue() {

		return value;

	}

};

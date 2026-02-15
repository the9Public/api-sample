package the9a.sample.api_sample.common.typeHandler;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.ibatis.type.Alias;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

@Alias("safeDbPi")
public class SafeCryptoPiHandler extends BaseTypeHandler<String> {

	@Override
	public void setNonNullParameter(PreparedStatement ps, int i, String parameter, JdbcType jdbcType)
			throws SQLException {

		ps.setString(i, SafeCrypto.encPI(parameter));

	}

	@Override
	public String getNullableResult(ResultSet rs, String columnName) throws SQLException {

		return SafeCrypto.decPI(rs.getString(columnName));

	}

	@Override
	public String getNullableResult(ResultSet rs, int columnIndex) throws SQLException {

		return SafeCrypto.decPI(rs.getString(columnIndex));

	}

	@Override
	public String getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {

		return SafeCrypto.decPI(cs.getString(columnIndex));

	}

}

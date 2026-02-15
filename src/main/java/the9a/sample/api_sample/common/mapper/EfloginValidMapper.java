package the9a.sample.api_sample.common.mapper;

import java.util.HashMap;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface EfloginValidMapper {

	Integer validIdPw(HashMap<String, String> param);

}

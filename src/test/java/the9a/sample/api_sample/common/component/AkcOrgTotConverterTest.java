package the9a.sample.api_sample.common.component;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import the9UtilPack.JsonMapperUtil;
import the9a.sample.api_sample.common.model.table.AkcOrgTotDTO;
import the9a.sample.api_sample.model.commonItem.AkcAuthDSumResponseItemDTO;

@SpringBootTest(classes = AkcOrgTotConverter.class)
//@ContextConfiguration ( classes = SlipSpringBootTestConfig.class )
//@Transactional
//@ActiveProfiles ( profiles = {
//	"!"
//} )
@Slf4j
class AkcOrgTotConverterTest {

	@Autowired
	AkcOrgTotConverter converer;

	@Test
	void testConvert() throws JsonProcessingException {

		List<AkcAuthDSumResponseItemDTO> testDTOList = new ArrayList<AkcAuthDSumResponseItemDTO>();
		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260101", "00", "111222333", "1111122333", 1, 10000L, 1,
				10000L, 0, 0L));
		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260101", "01", "111222332", "1111122333", 3, 12000L, 1,
				15000L, 2, -3000L));
		testDTOList.add(
				new AkcAuthDSumResponseItemDTO("20260101", "02", "111222331", "1111122333", 1, 5000L, 1, 5000L, 0, 0L));
		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260101", "03", "111222330", "1111122333", 1, -5000L, 0, 0L, 1,
				-5000L));

		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260201", "00", "111222333", "1111122333", 1, 10000L, 1,
				10000L, 0, 0L));
		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260201", "01", "111222332", "1111122333", 3, 12000L, 1,
				15000L, 2, -3000L));
		testDTOList.add(
				new AkcAuthDSumResponseItemDTO("20260301", "00", "111222331", "1111122333", 1, 5000L, 1, 5000L, 0, 0L));
		testDTOList.add(new AkcAuthDSumResponseItemDTO("20260301", "01", "111222330", "1111122333", 1, -5000L, 0, 0L, 1,
				-5000L));

		List<AkcOrgTotDTO> res = converer.convert("test", testDTOList);

		log.info(JsonMapperUtil.toJsonString(res));

	}

}

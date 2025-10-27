package racingcar.service;

import static org.junit.jupiter.api.Assertions.*;
import static racingcar.domain.enums.NumberTypeGameRule.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ValidatorServiceTest {
	private StringUtilService stringUtilService = StringUtilService.getInstance();

	@DisplayName("구분자로_차량_이름_분리_시_차량_카운트_체크_테스트")
	@Test
	void shouldReturnCorrectCarCountWhenSplitByDelimiter() {
		// given
		String carName = "tobi1, jun1";
		// when
		Integer carCount = stringUtilService.splitByComma(carName).size();
		// then
		assertEquals(2, carCount);
	}

}

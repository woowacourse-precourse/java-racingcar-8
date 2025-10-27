package racingcar.service;

import static org.junit.jupiter.api.Assertions.*;
import static racingcar.domain.enums.NumberTypeGameRule.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import racingcar.domain.enums.ValidationMsg;

public class ValidatorServiceTest {
	private ValidatorService validatorService = ValidatorService.getInstance();
	private StringUtilService stringUtilService = StringUtilService.getInstance();

	// start: Singleton Holder
	private ValidatorServiceTest() {
	}

	private static class InnerValidatorService {
		private static final ValidatorServiceTest instance = new ValidatorServiceTest();
	}

	public static ValidatorServiceTest getInstance() {
		return InnerValidatorService.instance;
	}
	// end: Singleton Holder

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

	@DisplayName("자동차_이름이_5글자_이하일_때_통과_테스트")
	@Test
	void 자동차_이름이_5글자_이하일_때_통과_테스트() {
		// given
		String carName = "tobi1, jun1";
		// when
		Boolean passByCarName = validatorService.isPassCarNameLength(carName);
		// then
		assertTrue(passByCarName);
	}

	@DisplayName("자동차_이름이_5글자_이상일_때_실패_테스트")
	@Test
	void 자동차_이름이_5글자_이상일_때_실패_테스트() {
		// given
		String carName = "tobi56, jun1";
		// when
		Boolean passByCarName = validatorService.isPassCarNameLength(carName);
		// then
		assertFalse(passByCarName);
	}

	public ValidationMsg validationCarName(String carName) {
		if (carName == null) return ValidationMsg.NULL_TYPE;
		if (carName.isEmpty()) return ValidationMsg.EMPTY_TYPE;
		if (!validatorService.isPassCarNameLength(carName)) return ValidationMsg.CAR_NAME_OVER_FIVE;
		if (this.isDuplicateUserInput(carName)) return ValidationMsg.NOT_DUPLICATE_NAME;
		return ValidationMsg.PROPER_TYPE;
	}

	// 중복 입력된 값이 있는지 체크
	public boolean isDuplicateUserInput(String userInput) {
		String[] arrUserInput = userInput.split("");
		Set<String> userInputSet = new HashSet<>();
		for (String userInputNum : arrUserInput) {
			userInputSet.add(userInputNum);
		}
		return (arrUserInput.length != userInputSet.size());
	}

	public ValidationMsg validationCarRaceTimes(String RaceTimes) {
		if (RaceTimes == null) return ValidationMsg.NULL_TYPE;
		if (RaceTimes.isEmpty()) return ValidationMsg.EMPTY_TYPE;
		try { Integer.valueOf(RaceTimes); } catch (NumberFormatException e) { return ValidationMsg.NOT_NUMBER; }
		if (RaceTimes.equals("0")) return ValidationMsg.ZERO_TYPE;
		return ValidationMsg.PROPER_TYPE;
	}
}

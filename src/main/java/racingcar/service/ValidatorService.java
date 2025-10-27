package racingcar.service;

import racingcar.domain.enums.NumberTypeGameRule;

public class ValidatorService {
	private StringUtilService stringUtilService = StringUtilService.getInstance();
	private ValidatorService() {
	}
	private static class ValidatorServiceHolder {
		private static final ValidatorService VALIDATOR_SERVICE = new ValidatorService();
	}
	public static ValidatorService getInstance() {
		return ValidatorServiceHolder.VALIDATOR_SERVICE;
	}

	public boolean isPassCarNameLength(String carName) {
		for (String eachCar : stringUtilService.splitByComma(carName)) {
			if (eachCar.length() > NumberTypeGameRule.MAX_CAR_NAME_LENGTH.getValue()) return false;
		}
		return true;
	}
}

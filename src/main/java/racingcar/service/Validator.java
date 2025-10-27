package racingcar.service;

import racingcar.controller.dto.RacingRequest;
import racingcar.domain.Car;
import racingcar.domain.Delimiter;
import racingcar.domain.ExceptionMessage;
import racingcar.domain.Racing;

public class Validator {
    public static void validateRacingRequest(RacingRequest request) {
        String carNames = request.carNames();
        String totalTurn = request.totalTurn();

        Validator.validateCarNames(carNames);
        Validator.validateTotalTurn(totalTurn);
    }

    public static void validateCarNames(String carNames) {
        if (carNames.endsWith(Delimiter.SYMBOL))
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CAR_LIST.getMessage());

        String[] carNameArray = carNames.split(Delimiter.SYMBOL);

        for (String carName : carNameArray) {
            validateCarName(carName);
        }
    }

    public static void validateCarName(String carName) {
        if (carName.length() > Car.NAME_MAX_LENGTH)
            throw new IllegalArgumentException(ExceptionMessage.INVALID_LENGTH_CAR_NAME.getMessage());
        if (carName.isBlank())
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CAR_LIST.getMessage());
    }

    public static void validateTotalTurn(String totalTurn) {
        int parseTotalTurn;

        try {
            parseTotalTurn = Integer.parseInt(totalTurn);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.NOT_NUMBER_TOTAL_TURN.getMessage());
        }

        if (parseTotalTurn < Racing.TOTAL_TURN_MINIMUM) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_TOTAL_TURN.getMessage());
        }
    }
}

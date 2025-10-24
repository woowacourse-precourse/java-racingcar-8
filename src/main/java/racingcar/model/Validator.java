package racingcar.model;

public class Validator {
    public final static int CAR_NAME_MAX_LENGTH = 5;
    public final static int TOTAL_TURN_MINIMUM = 0;
    public final static String OFFICIAL_DELIMITER = ",";

    public static void validateRacingRequest(RacingRequest request) {
        String carNames = request.carNames();
        String totalTurn = request.totalTurn();

        Validator.validateCarNames(carNames);
        Validator.validateTotalTurn(totalTurn);
    }

    public static void validateCarNames(String carNames) {
        if (carNames.endsWith(OFFICIAL_DELIMITER))
            throw new IllegalArgumentException(ExceptionMessage.INVALID_CAR_LIST.getMessage());

        String[] carNameArray = carNames.split(OFFICIAL_DELIMITER);

        for (String carName : carNameArray) {
            if (carName.length() > CAR_NAME_MAX_LENGTH)
                throw new IllegalArgumentException(ExceptionMessage.INVALID_LENGTH_CAR_NAME.getMessage());
            if (carName.isBlank())
                throw new IllegalArgumentException(ExceptionMessage.INVALID_CAR_LIST.getMessage());
        }
    }

    public static void validateTotalTurn(String totalTurn) {
        int parseTotalTurn;

        try {
            parseTotalTurn = Integer.parseInt(totalTurn);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.NOT_NUMBER_TOTAL_TURN.getMessage());
        }

        if (parseTotalTurn < TOTAL_TURN_MINIMUM) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_TOTAL_TURN.getMessage());
        }
    }
}

package racingcar.model;

import racingcar.util.Config;
import racingcar.util.ExceptionMessages;
import racingcar.util.InputValidator;

public class RaceNumber {

    private final int raceNumber;

    public RaceNumber(String input) {
        InputValidator.checkNull(input, ExceptionMessages.INPUT_NULL);
        InputValidator.checkEmpty(input, ExceptionMessages.INPUT_EMPTY);
        int parsedNumber = parseNumber(input);
        checkNumericRange(parsedNumber);
        this.raceNumber = parsedNumber;
    }

    private int parseNumber(String input) {
        try {
            int parsedNumber = Integer.parseInt(input);
            return parsedNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    ExceptionMessages.ERROR.get() + ExceptionMessages.RACE_NUMBER_WRONG_FORMAT.get());
        }
    }

    public int getRaceNumber() {
        return raceNumber;
    }

    private void checkNumericRange(int input) {
        if (input < Config.MINIMUM_RACE_NUMBER.get()) {
            throw new IllegalArgumentException(
                    ExceptionMessages.ERROR.get() + ExceptionMessages.RACE_NUMBER_UNDER_MINIMUM.get());
        }
    }

}

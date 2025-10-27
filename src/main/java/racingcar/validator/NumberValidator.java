package racingcar.validator;

import static racingcar.message.ErrorMessage.TRY_COUNT_IS_NOT_POSITIVE_NUMBER;

public class NumberValidator {

    public static void validateNumber(String value) {
        try {
            int number = Integer.parseInt(value);
            validatePositiveNumber(number);
        }catch (NumberFormatException e){
            throw new NumberFormatException(TRY_COUNT_IS_NOT_POSITIVE_NUMBER.getMessage());
        }
    }

    private static void validatePositiveNumber(int number) {
        if (number <= 0) {
            throw new NumberFormatException(TRY_COUNT_IS_NOT_POSITIVE_NUMBER.getMessage());
        }
    }

}

package racingcar.validator;

import racingcar.exception.ErrorMessage;

import java.util.Arrays;
import java.util.List;

public class Validator {

    private static final int MAX_NAME_LENGTH = 5;

    public static List<String> validateAndParseCarNames(String input){
        if(input == null || input.isEmpty())
            throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.getMessage());

        List<String> names = Arrays.asList(input.split(",",-1));
        for(String carName : names){
            if(carName.isEmpty())
                throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.getMessage());
            if(carName.length() > MAX_NAME_LENGTH)
                throw new IllegalArgumentException(ErrorMessage.INVALID_NAME_LENGTH.getMessage());
        }

        return names;
    }

    public static int validateAndParseTryCount(String input){
        try{
            int count = Integer.parseInt(input);
            if(count <= 0)
                throw new IllegalArgumentException(ErrorMessage.TRIAL_COUNT_NOT_A_POSITIVE_NUMBER.getMessage());
            return count;
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.TRIAL_COUNT_NOT_A_POSITIVE_NUMBER.getMessage());
        }
    }
}

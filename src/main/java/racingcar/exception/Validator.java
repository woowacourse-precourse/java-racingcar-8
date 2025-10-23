package racingcar.exception;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    // 자동차 도메인 검증 모음
    public static void validateCarName(String CarName){
        validateLengthOfName(CarName);
        validateNotEmpty(CarName);
    }

    // 빈 문자열 검사
    public static void validateNotEmpty(String inputMessage){
            if (inputMessage==null || inputMessage.isEmpty()){
                throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
            }
    }

    // ,로 시작 안하는지 검증
    public static void validateNotStartByComma(String inputMessage){
        Pattern pattern=Pattern.compile("^,");
        Matcher matcher= pattern.matcher(inputMessage);
        if (matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_START_CHAR.getMessage());
        }
    }

    // ,로 안 끝나는지 검증
    public static void validateNotEndByComma(String inputMessage){
        Pattern pattern=Pattern.compile(",$");
        Matcher matcher= pattern.matcher(inputMessage);
        if (matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_END_CHAR.getMessage());
        }
    }

    // 숫자인지 검증
    public static void validateIsInteger(String inputMessage){
        try {
            Integer.parseInt(inputMessage);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_TRY_NUMBER.getMessage());
        }
    }

    // 자동차 이름은 5자 이하만 가능합니다.
    public static void validateLengthOfName(String carName){
        if (carName.length()>5){
            throw new IllegalArgumentException(ErrorMessage.TOO_LONG_CAR_NAME.getMessage());
        }
    }



}

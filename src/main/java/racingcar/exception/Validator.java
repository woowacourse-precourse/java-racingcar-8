package racingcar.exception;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    // 빈 문자열 검사
    public static void validateNotEmpty(String inputMessage){
            if (inputMessage==null || inputMessage.isEmpty()){
                throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
            }
    }

    //    INVALID_START_CHAR(",가 아닌 문자로 시작해야합니다"),
    //    INVALID_END_CHAR(",가 아닌 문자로 끝나야합니다"),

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

    // 시도횟수 숫자인지 검증
    public static void validateTryIsInteger(String inputMessage){
        try {
            Integer.parseInt(inputMessage);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_TRY_NUMBER.getMessage());
        }
    }


}

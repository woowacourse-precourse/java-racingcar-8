package racingcar.exception;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    // 자동차 도메인 검증 모음
    public static void validateCarName(String CarName){
        validateLengthOfName(CarName);
        validateNotEmpty(CarName);
        validateCarNameIsNotBlank(CarName);
    }

    // 빈 문자열 검사
    public static void validateNotEmpty(String inputMessage){
            if (inputMessage == null || inputMessage.isEmpty()){
                throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
            }
    }

    // ,로 시작 안하는지 검증
    public static void validateNotStartByComma(String inputMessage){
        Pattern pattern = Pattern.compile("^,");
        Matcher matcher = pattern.matcher(inputMessage);
        if (matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_START_CHAR.getMessage());
        }
    }

    // ,로 안 끝나는지 검증
    public static void validateNotEndByComma(String inputMessage){
        Pattern pattern = Pattern.compile(",$");
        Matcher matcher = pattern.matcher(inputMessage);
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

    // 같은 자동차 이름은 입력할 수 없다.
    public static void validateCarNameIsUnique(List<String> carNameList){
        Set<String> carNameSet = new HashSet<>(carNameList);
        if (carNameSet.size() != carNameList.size()){
            throw new IllegalArgumentException(ErrorMessage.NOT_UNIQUE_CAR_NAME.getMessage());
        }
    }

    // 자동차 이름은 5자 이하만 가능합니다.
    public static void validateLengthOfName(String carName){
        if (carName.length() > 5){
            throw new IllegalArgumentException(ErrorMessage.TOO_LONG_CAR_NAME.getMessage());
        }
    }

    // 자동차 이름은 공백일 수 없습니다.
    public static void validateCarNameIsNotBlank(String carName){
        if (carName.isBlank()){
            throw new IllegalArgumentException(ErrorMessage.NOT_BLANK_CAR_NAME.getMessage());
        }
    }
}

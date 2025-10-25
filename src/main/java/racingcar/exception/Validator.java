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

    // 자동차 리스트 검증 모음
    public static void validateCarNameList(List<String> carNameList){
        validateCarIsEnough(carNameList);
        validateCarNameIsUnique(carNameList);
    }

    // 자연수인지 검증
    public static void validateIsNaturalNumber(String inputMessage){
        validateIsInteger(inputMessage);
        Integer number = Integer.parseInt(inputMessage);
        if (number <= 0){
            throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_NUMBER.getMessage());
        }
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
            throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_NUMBER.getMessage());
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

    // 같은 자동차 이름은 입력할 수 없다.
    public static void validateCarNameIsUnique(List<String> carNameList){
        Set<String> carNameSet = new HashSet<>(carNameList);
        if (carNameSet.size() != carNameList.size()){
            throw new IllegalArgumentException(ErrorMessage.NOT_UNIQUE_CAR_NAME.getMessage());
        }
    }

    // 자동차는 두 대 이상이어야 합니다.
    public static void validateCarIsEnough(List<String> carNameList){
        if (carNameList.size() < 2){
            throw new IllegalArgumentException(ErrorMessage.LACK_CAR_ERROR.getMessage());
        }
    }
}

package racingcar.validator;

import java.util.regex.Pattern;

public class InputValidate {

    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;

    public static void validateNotBlank(String input, String field) {
        if(input.isBlank() || input == null) {
            throw new IllegalArgumentException(field + "은 빈 값이 될 수 없습니다.");
        }
    }

    public static void validateCarNameLength(String carName){
        int carNameLength = carName.length();

        if(carNameLength < MIN_NAME_LENGTH || carNameLength > MAX_NAME_LENGTH){
            throw new IllegalArgumentException(
                    "자동차 이름은 " + MIN_NAME_LENGTH + "~" + MAX_NAME_LENGTH + "자여야합니다.");
        }
    }

    public static void validateSeparatorSpacing(String carNameInput){
        if(Pattern.compile(",\\s+").matcher(carNameInput).find()){
            throw new IllegalArgumentException("구분자 뒤에 입력을 해주세요!");
        }
    }
}

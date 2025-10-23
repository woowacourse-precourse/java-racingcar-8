package racingcar.util;

import java.util.regex.Pattern;

public class Validator {

    private static final Validator validator = new Validator();

    private Validator(){};

    public static Validator getInstance() {
        return validator;
    }


    static final String INPUT_PATTERN = "^.+(,.+)*$";


    public void validate(String input) {

        if (!Pattern.matches(INPUT_PATTERN, input)) {
            throw new IllegalArgumentException("입력 형식이 맞지 않습니다.");
        }
    }


}

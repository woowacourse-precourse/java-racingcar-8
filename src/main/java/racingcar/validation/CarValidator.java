package racingcar.validation;

import java.util.List;

public class CarValidator {

    public static void carNameFormat(List<String> tokens) {
        for (String token : tokens) {
            InputValidator.lengthLimit(token); // 이름은 5자 이하인지 검증.
            InputValidator.alphaNumericOnly(token);
        }
    }


}

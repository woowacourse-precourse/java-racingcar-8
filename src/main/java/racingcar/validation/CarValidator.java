package racingcar.validation;

import java.util.List;

public class CarValidator {

    public static void carNameFormat(List<String> carNames) {
        for (String name : carNames) {
            InputValidator.lengthLimit(name); // 이름은 5자 이하인지 검증.
            InputValidator.alphaNumericOnly(name);
        }
    }


}

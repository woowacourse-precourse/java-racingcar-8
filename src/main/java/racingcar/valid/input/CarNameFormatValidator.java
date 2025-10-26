package racingcar.valid.input;

import racingcar.valid.Validator;

import static racingcar.parser.CarNameInputParser.defaultParser;

public class CarNameFormatValidator implements Validator {

    private static final int DEFAULT_LENGTH = 5;

    @Override
    public void valid(String carName) {
        isBlankCheck(carName);
        lengthCheck(carName);
    }

    private void isBlankCheck(String data) {
        boolean result = defaultParser(data).stream()
                .anyMatch(String::isBlank);

        if (result) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을수 없습니다");
        }
    }

    private void lengthCheck(String data) {
        boolean result = defaultParser(data).stream()
                .anyMatch(name -> name.length() > DEFAULT_LENGTH);

        if (result) {
            throw new IllegalArgumentException("자동차 이름의 길이가 5자 초과 합니다.");
        }
    }

}

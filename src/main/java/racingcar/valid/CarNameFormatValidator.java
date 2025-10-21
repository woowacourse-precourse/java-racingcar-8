package racingcar.valid;

public class CarNameFormatValidator {

    private static final int DEFAULT_LENGTH = 5;

    public void valid(String carName) {

        lengthCheck(carName);
        isEmptyCheck(carName);
    }

    private void lengthCheck(String data) {
        if (data.length() > DEFAULT_LENGTH) {
            throw new IllegalArgumentException("자동차 이름의 길이가 5자 초과 합니다.");
        }
    }


    private void isEmptyCheck(String data) {
        if (data.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을수 없습니다");
        }
    }
}

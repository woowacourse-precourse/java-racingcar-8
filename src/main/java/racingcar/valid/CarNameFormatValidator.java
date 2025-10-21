package racingcar.valid;

public class CarNameFormatValidator {

    public void valid(String carName) {

        CarNameLengthValid.check(carName, 5);

        CarNameIsEmptyValid.check(carName);
    }

    private static final class CarNameLengthValid {

        public static void check(String data, int length) {
            if (data.length() > length) {
                throw new IllegalArgumentException("자동차 이름의 길이가 5자 초과 합니다.");
            }
        }
    }

    private static final class CarNameIsEmptyValid {

        public static void check(String data) {
            if (data.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을수 없습니다");
            }
        }
    }
}

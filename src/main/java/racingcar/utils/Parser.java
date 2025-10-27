package racingcar.utils;

public class Parser {

    private Parser () {}

    public static String[] parseCarNames(String carInput) {
        if (carInput == null || carInput.isEmpty()) {
            throw new IllegalArgumentException();
        }
        String[] carNames = carInput.split(",");
        for (String name : carNames) {
            if (name.trim().length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
            }
        }

        return carNames;
    }
}

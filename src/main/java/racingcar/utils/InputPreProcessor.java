package racingcar.utils;

public class InputPreProcessor {
    public static String[] processCarNames(String input) {
        String[] names = input.split(",");
        for (int i = 0; i < names.length; i++) {
            String carName = names[i].trim();

            validateCarName(carName);

            names[i] = carName;
        }
        return names;
    }

    public static int processTryCount(String input) {
        String trimmedInput = input.trim();

        validateTryCount(trimmedInput);

        return Integer.parseInt(trimmedInput);
    }

    private static void validateCarName(String carName) {
        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }

        if (carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
    }

    private static void validateTryCount(String tryCount) {
        if (!isNumeric(tryCount)) {
            throw new IllegalArgumentException("시도 횟수가 적절하지 않습니다.");
        }

        if (Integer.parseInt(tryCount) <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
        }
    }

    private static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

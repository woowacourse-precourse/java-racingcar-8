package racingcar;

public class InputValidator {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final String CAR_NAME_DELIMITER = ",";

    public static void validateCarName(String carNamesInput){
        if (carNamesInput == null || carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다..");
        }
        String[] carNames = carNamesInput.split(CAR_NAME_DELIMITER);
        for (String carName : carNames) {
            if (carName.trim().length() > MAX_CAR_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 최대 " + MAX_CAR_NAME_LENGTH + "자 이하만 가능합니다.");
            }
            if (carName.trim().isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
        }
    }

    public static int validateTryCount(String tryCountInput){
        if (!isInteger(tryCountInput)) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        int tryCount = Integer.parseInt(tryCountInput);
        if (tryCount < 0) {
            throw new IllegalArgumentException("시도 횟수는 음수일 수 없습니다.");
        }
        return tryCount;
    }

    private static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

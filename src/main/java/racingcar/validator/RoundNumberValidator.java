package racingcar.validator;

public class RoundNumberValidator {

    private RoundNumberValidator() {
    }

    public static void validate(String inputRoundNumber) {
        validateIsNumeric(inputRoundNumber);
        int roundNumber = Integer.parseInt(inputRoundNumber);
        filterNegativeOrZeroNumber(roundNumber);
    }

    private static void validateIsNumeric(String inputRoundNumber) {
        try {
            Integer.parseInt(inputRoundNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자로만 이루어져야합니다.");
        }
    }

    private static void filterNegativeOrZeroNumber(Integer roundNumber) {
        if (roundNumber <= 0) {
            throw new IllegalArgumentException("레이싱 라운드 숫자는 1이상이어야 합니다.");
        }
    }
}

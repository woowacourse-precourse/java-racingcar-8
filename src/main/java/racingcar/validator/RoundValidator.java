package racingcar.validator;

public class RoundValidator {

    public static final int MIN_ROUND = 1;
    public static final String INVALID_ROUND_ERROR_MESSAGE = String.format("횟수는 %d 이상이어야 합니다.", MIN_ROUND);

    public static void validate(int roundCount) {
        if (roundCount < MIN_ROUND) {
            throw new IllegalArgumentException(INVALID_ROUND_ERROR_MESSAGE);
        }
    }
}

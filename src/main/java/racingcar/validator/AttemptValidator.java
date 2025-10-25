package racingcar.validator;

public class AttemptValidator {

    private static final int MIN_ATTEMPTS = 1;

    public static int validateAndParse(String input) {
        try {
            int attempts = Integer.parseInt(input);
            validateAttempts(attempts);
            return attempts;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 입력되었습니다.");
        }
    }

    public static void validateAttempts(int attempts) {
        if(attempts < MIN_ATTEMPTS){
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
    
}

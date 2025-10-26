package racingcar.application;

public class RoundParser {

    public int parse(String rawUserInput) {
        int roundNumber = parseToInteger(rawUserInput);
        validatePositive(roundNumber);
        return roundNumber;
    }

    private void validatePositive(int roundNumber) {
        if (roundNumber <= 0) {
            throw new IllegalArgumentException("라운드 수는 양수만 입력 가능합니다");
        }
    }

    private int parseToInteger(String rawUserInput) {
        try {
            return Integer.parseInt(rawUserInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 이외의 값을 입력할 수 없습니다");
        }

    }
}

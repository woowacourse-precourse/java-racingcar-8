package racingcar.domain;

public class GameRule {
    private static final int MAX_NAME_LENGTH = 5;

    public void validateCarName(String name) {
        if (name.trim().isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
    }
}

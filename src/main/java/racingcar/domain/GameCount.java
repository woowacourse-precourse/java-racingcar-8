package racingcar.domain;

public class GameCount {
    private final int value;

    private GameCount(int value) {
        this.value = value;
    }

    public static GameCount from(String input) {
        int count = parseGameCount(input);
        validatePositiveNumberCount(count);
        return new GameCount(count);
    }

    public int getValue() {
        return value;
    }

    private static int parseGameCount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("게임 횟수는 숫자만 가능합니다.");
        }
    }

    private static void validatePositiveNumberCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("게임 횟수는 1 이상이어야 합니다.");
        }
    }

}

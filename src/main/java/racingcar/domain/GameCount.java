package racingcar.domain;

public class GameCount {
    private final int value;

    private GameCount(int value) {
        this.value = value;
    }

    public static GameCount from(String input) {
        validateNullCount(input);
        validateBlankCount(input);

        int count = parseGameCount(input);
        validatePositiveNumberCount(count);

        return new GameCount(count);
    }

    public int getValue() {
        return value;
    }

    private static void validateNullCount(String name) {
        if (name == null) {
            throw new IllegalArgumentException("게임 횟수는 null 이 될 수 없습니다.");
        }
    }

    private static void validateBlankCount(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("게임 횟수는 빈 문자열이 될 수 없습니다.");
        }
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

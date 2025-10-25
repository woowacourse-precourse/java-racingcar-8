package racingcar.validation;

public class PlayerNameValidator {

    private static final int LIMIT_NAME_LENGTH = 5;

    public static void validateName(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            throw new IllegalArgumentException("player의 이름에는 공백이나 null이 들어갈 수 없습니다.");
        }

        if (playerName.length() > LIMIT_NAME_LENGTH) {
            throw new IllegalArgumentException("Player의 이름은 최대 5글자 입니다.");
        }
    }
}

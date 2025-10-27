package racingcar.model;

public record CarName(
        String name
) {
    private static final int MAX_NAME_LENGTH = 5;

    public CarName {
        if (name == null) {
            throw new IllegalArgumentException("자동차 이름은 필수 입니다.");
        }

        if (name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(String.format("자동차 이름은 0이상 %d자 이상만 가능합니다.", MAX_NAME_LENGTH));
        }
    }
}

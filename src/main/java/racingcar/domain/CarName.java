package racingcar.domain;

public record CarName(String carName) {

    private static final int NAME_MIN_LENGTH = 1;
    private static final int NAME_MAX_LENGTH = 5;

    public CarName {
        if (carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("공백 이름은 허용되지 않습니다");
        }

        if (carName.length() < NAME_MIN_LENGTH || carName.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException(
                    String.format("이름은 %d자 이상 %d자 이하여야 합니다", NAME_MIN_LENGTH, NAME_MAX_LENGTH)
            );
        }
    }
}

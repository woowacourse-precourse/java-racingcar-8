package racingcar;

public class ValidateInput {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final int MIN_CAR_NAME_LENGTH = 1;

    public void validateCarNameLength(String carName) {
        if (carName.length() >= MAX_CAR_NAME_LENGTH || carName.length() <= MIN_CAR_NAME_LENGTH ) {
            throw new IllegalArgumentException();
        }
    }
}

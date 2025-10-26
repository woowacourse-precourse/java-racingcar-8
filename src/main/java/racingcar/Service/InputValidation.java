package racingcar.Service;

public class InputValidation {
    public static void checkIsEmpty(String racingCarNames) {
        if (racingCarNames.isEmpty()) {
            throw new IllegalStateException("입력이 없습니다.");
        }
    }
    public static void inputValidation(String racingCarNames) throws IllegalArgumentException{
        checkIsEmpty(racingCarNames);
    }
}

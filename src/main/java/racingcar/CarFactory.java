package racingcar;

public class CarFactory {
    
    private static void validateInput(String input) {
        if (input.isEmpty() || input.isBlank())
            throw new IllegalArgumentException("경주할 자동차를 등록해야합니다.");
    }

}

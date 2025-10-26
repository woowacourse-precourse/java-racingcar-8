package racingcar;

public class Application {
    public static void main(String[] args) {
        try {
            String[] carNames = InputView.getCarNames();
            int tryCount = InputView.getTryCount();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

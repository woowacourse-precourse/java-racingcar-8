package racingcar;

public class Application {
    public static void main(String[] args) {
        String namesInput = InputView.readCarNames();
        Cars cars = new Cars(namesInput);

        int attemptCount = readAndValidAttemptCount();

        GameController gameController = new GameController(cars, attemptCount);

        OutputView.printResultHeader();
        gameController.playGame();

        OutputView.printWinenrs(cars.findWinners());
    }

    private static int readAndValidAttemptCount() {
        String countInput = InputView.readAttemptCount();

        try {
            int count = Integer.parseInt(countInput);

            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1이상이어야 합니다.");
            }

            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자를 입력해야 합니다.");
        }
    }
}

package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class RacingGameController {

    public void run() {
        List<String> carNames = inputCarNames();
        int attemptCount = inputAttemptCount();

        System.out.println();

        RacingGame racingGame = new RacingGame(carNames);

        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {
            racingGame.playRound();
            printResult(racingGame.getCars());
        }

        printWinners(racingGame.getWinners());
    }

    private List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return InputValidator.validateCarNames(input);
    }

    private int inputAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return InputValidator.validateAttemptCount(input);
    }

    private void printResult(List<Car> cars) {
        for (Car car : cars) {
            String progress = car.getProgress();
            System.out.println(car.getName() + " : " + progress);
        }
        System.out.println();
    }

    private void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winners));
    }
}


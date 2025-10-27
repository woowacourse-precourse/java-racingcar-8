package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<String> carNames = readAndParseCarNames();
        int attemptCount = readAndParseAttemptCount();

        RacingGame game = new RacingGame(carNames);
        playGameWithOutput(game, attemptCount);

        List<String> winners = WinnerFinder.findWinners(game.getCars());
        OutputView.printWinners(winners);
    }

    private static List<String> readAndParseCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return InputValidator.parseCarNames(input);
    }

    private static int readAndParseAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return InputValidator.parseAttemptCount(input);
    }

    private static void playGameWithOutput(RacingGame game, int attemptCount) {
        System.out.println();
        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {
            game.playRound();
            OutputView.printRoundResult(game.getCars());
        }
    }
}

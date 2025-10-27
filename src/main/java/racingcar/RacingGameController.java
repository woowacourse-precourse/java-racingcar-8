package main.java.racingcar;

import camp.nextstep.edu.missionutils.Console;
import main.java.racingcar.InputValidator;
import main.java.racingcar.RacingGame;

public class RacingGameController {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRIAL_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String RESULT_MESSAGE = "\n실행 결과";

    public void run() {
        String[] carNames = inputCarNames();
        int trialCount = inputTrialCount();

        RacingGame game = new RacingGame(carNames);
        System.out.println(RESULT_MESSAGE);
        game.start(trialCount);

        printWinners(game.getWinners());
    }

    private String[] inputCarNames() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
        String input = Console.readLine();
        return InputValidator.validateAndParseCarNames(input);
    }

    private int inputTrialCount() {
        System.out.println(INPUT_TRIAL_COUNT_MESSAGE);
        String input = Console.readLine();
        return InputValidator.validateAndParseTrialCount(input);
    }

    private void printWinners(String[] winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

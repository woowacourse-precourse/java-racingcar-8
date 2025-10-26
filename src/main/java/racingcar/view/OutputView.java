package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ATTEMPT_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String GAME_START_MESSAGE = "실행 결과";
    private static final String NEW_LINE = "\n";
    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";

    public void printCarNamePrompt() {
        System.out.println(CAR_NAME_PROMPT);
    }

    public void printAttemptCountPrompt() {
        System.out.println(ATTEMPT_COUNT_PROMPT);
    }

    public void printStartMessage() {
        System.out.println(NEW_LINE + GAME_START_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        StringBuilder sb = new StringBuilder();

        for (Car car : cars) {
            sb.append(car.getName())
              .append(" : ")
              .append("-".repeat(car.getMoveCount()))
              .append(NEW_LINE);
        }

        System.out.println(sb);
    }

    public void printWinners(List<String> winnerNames) {
        System.out.println(WINNER_MESSAGE_PREFIX + String.join(", ", winnerNames));
    }
}

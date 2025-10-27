package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {
    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUND_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";
    private static final String POSITION_SYMBOL = "-";
    private static final String NAME_SEPARATOR = " : ";
    private static final String WINNER_SEPARATOR = ", ";

    public void printCarNamesInputMessage() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);
    }

    public void printRoundCountInputMessage() {
        System.out.println(ROUND_COUNT_INPUT_MESSAGE);
    }

    public void printResultMessage() {
        System.out.println();
        System.out.println(RESULT_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarStatus(car);
        }
        System.out.println();
    }

    private void printCarStatus(Car car) {
        System.out.println(car.getName() + NAME_SEPARATOR + generatePositionSymbol(car.getPosition()));
    }

    private String generatePositionSymbol(int position) {
        return POSITION_SYMBOL.repeat(Math.max(0, position));
    }

    public void printWinners(List<String> winners) {
        System.out.println(WINNER_MESSAGE + String.join(WINNER_SEPARATOR, winners));
    }
}

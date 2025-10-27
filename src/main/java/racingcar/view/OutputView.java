package racingcar.view;

import java.util.List;
import racingcar.domain.Cars;

public class OutputView {
    private static final String REQUEST_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String REQUEST_ROUNDS_MASSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String FINAL_WINNER_MESSAGE = "최종 우승자 : ";

    public void requestCarNames() {
        System.out.println(REQUEST_CAR_NAMES_MESSAGE);
    }

    public void requestRounds() {
        System.out.println(REQUEST_ROUNDS_MASSAGE);
    }

    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }


    public void printCarsState(Cars cars) {
        List<String> messages = MessageFormatter.carsForm(cars);
        for (String message : messages) {
            System.out.println(message);
        }
        System.out.println();
    }

    public void printWinner(Cars winnerCars) {
        System.out.print(FINAL_WINNER_MESSAGE);
        String winners = MessageFormatter.winnerForm(winnerCars);
        System.out.println(winners);
    }
}

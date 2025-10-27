package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    private static final String GAME_RESULT_MESSAGE = "실행 결과";
    private static final String FINAL_WINNER_MESSAGE = "최종 우승자 : ";

    public void printGameResultMessage() {
        System.out.print('\n' + GAME_RESULT_MESSAGE);
    }

    public void printRound(List<Car> cars) {
        System.out.println();
        for (Car car : cars) {
            System.out.print(car.getName() + " : ");
            System.out.println("-".repeat(car.getPosition()));
        }
    }

    public void printFinalWinner(List<Car> winners) {
        System.out.print('\n' + FINAL_WINNER_MESSAGE);
        StringBuilder sb = new StringBuilder();
        for (Car winner : winners) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(winner.getName());
        }
        System.out.println(sb);
    }
}

package racingcar.view;

import java.util.List;
import racingcar.common.observer.RacingObserver;
import racingcar.domain.Car;

public class OutputView implements RacingObserver {

    private static final String ROUND_START = "실행 결과";
    private static final String FINAL_WINNER = "최종 우승자 : ";
    private static final String JOIN_DELIMITER = ", ";

    @Override
    public void onGameStart() {
        System.out.println(ROUND_START);
    }

    @Override
    public void onRoundEnd(List<Car> roundResult) {
        for (Car car : roundResult) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    @Override
    public void onGameEnd(List<String> winners) {
        System.out.println(FINAL_WINNER + String.join(JOIN_DELIMITER, winners));
    }
}

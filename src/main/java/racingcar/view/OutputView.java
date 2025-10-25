package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.Racing;
import racingcar.model.RacingResponse;

public class OutputView {
    private static final String VISUALIZED_DASH = "-";

    public OutputView() {}

    public void result(RacingResponse response) {
        resultHeader();

        List<Racing> racings = response.racingContainer();
        List<String> winner = response.winnerNames();

        racings.forEach((racing -> resultProcess(racing.getCars())));
        winner(winner);

        Console.close();
    }

    public void resultHeader() {
        System.out.println("\n실행 결과");
    }

    public void resultProcess(List<Car> cars) {
        cars.forEach((this::dashStatus));
        System.out.println();
    }

    public void dashStatus(Car car) {
        String name = car.getName();
        int dashStatus = car.getDashStatus();

        String visualizeStatus = VISUALIZED_DASH.repeat(dashStatus);
        String str = String.format("%s : %s", name, visualizeStatus);

        System.out.println(str);
    }

    public void winner(List<String> winnerList) {
        String winner = String.join(", ", winnerList);
        System.out.println("최종 우승자 : " + winner);
    }
}

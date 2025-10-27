package racingcar.view;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.NameList;
import racingcar.domain.Racing;
import racingcar.controller.dto.RacingResponse;

public class OutputView {

    public OutputView() {}

    public void result(RacingResponse response) {
        resultHeader();

        List<Racing> racings = response.racingContainer();
        NameList winner = response.winnerNames();

        racings.forEach((this::resultProcess));
        winner(winner);
    }

    private void resultHeader() {
        System.out.println("\n실행 결과");
    }

    private void resultProcess(Racing racing) {
        List<Car> cars = racing.getCars();
        cars.forEach((this::dashStatus));

        System.out.print("\n");
    }

    private void dashStatus(Car car) {
        String carToString = car.toString();

        System.out.println(carToString);
    }

    private void winner(NameList winnerList) {
        System.out.println("최종 우승자 : " + winnerList.toString());
    }
}

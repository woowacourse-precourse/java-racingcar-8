package racingcar.domain.service;

import racingcar.domain.model.Car;
import racingcar.domain.model.Race;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.util.RaceConstant;

import java.util.List;

public class RaceService {

    public void startRace() {
        Output.printMessage(RaceConstant.ONBOARD_MESSAGE);

        List<String> cars = List.of(
            Input.getInput()
                .replaceAll(" ", "") // 공백 제거
                .split(",") // 콤마로 차량 이름 분리
        );

        Output.printMessage(RaceConstant.COUNT_INPUT_MESSAGE);

        int count;
        try {
            count = Integer.parseInt(Input.getInput());

            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        Race race = Race.create(cars, count);
        race.start();

        List<Car> winners = race.getWinners();

        Output.printMessage(RaceConstant.WINNER_MESSAGE + String.join(
            ", ",
            winners.stream()
                .map(Car::getName)
                .toList()
        ));
    }

}

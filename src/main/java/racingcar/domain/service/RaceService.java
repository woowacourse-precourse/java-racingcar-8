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

        List<String> cars = getCarNames();

        validateCarNames(cars);

        Output.printMessage(RaceConstant.COUNT_INPUT_MESSAGE);
        int count = getRaceCount();

        Race race = Race.create(cars, count);
        race.start();

        List<Car> winners = race.getWinners();

        Output.printWinners(winners);
    }

    private List<String> getCarNames() {
        return List.of(
            Input.getInput()
                .replaceAll(" ", "") // 공백 제거
                .split(",") // 콤마로 차량 이름 분리
        );
    }

    private void validateCarNames(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("차량 이름은 최소 한 개 이상 입력되어야 합니다.");
        }

        for (String name : carNames) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("각 차량 이름은 1자 이상 5자 이하이어야 합니다.");
            }
        }
    }

    private int getRaceCount() {
        try {
            int count = Integer.parseInt(Input.getInput());

            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }

            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

}

package racingcar.domain.service;

import racingcar.domain.model.Car;
import racingcar.domain.model.Race;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.util.RaceConstant;
import racingcar.util.RaceErrorConstant;

import java.util.List;

/**
 * 자동차 경주 게임의 전체 흐름을 관리하는 서비스 클래스.
 */
public class RaceService {
    /**
     * 경주를 시작한다.
     */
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
            throw new IllegalArgumentException(RaceErrorConstant.INVALID_CAR_INPUT);
        }

        for (String name : carNames) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException(RaceErrorConstant.INVALID_CAR_NAME_LENGTH);
            }

            if (!isValidCarName(name)) {
                throw new IllegalArgumentException(RaceErrorConstant.INVALID_CAR_NAME_FORMAT);
            }
        }
    }

    private int getRaceCount() {
        try {
            int count = Integer.parseInt(Input.getInput());

            if (count <= 0) {
                throw new IllegalArgumentException(RaceErrorConstant.INVALID_RACE_COUNT);
            }

            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(RaceErrorConstant.INVALID_RACE_COUNT_FORMAT);
        }
    }

    private boolean isValidCarName(String name) {
        return name.matches(RaceConstant.CAR_NAME_PATTERN);
    }

}

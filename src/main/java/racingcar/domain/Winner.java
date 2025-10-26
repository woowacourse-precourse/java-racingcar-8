package racingcar.domain;

import java.util.List;

public class Winner {

    private final List<String> carNameList;

    public Winner(List<String> carNameList) {
        this.carNameList = carNameList;
    }

    private int winnerMovePosition(List<Car> carList) {
        return carList.stream()
                .mapToInt(Car::getMovePosition)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("빈 차량 리스트입니다"));
    }

    public List<String> winnerCarNameList(List<Car> carList) {
        int maxPosition = winnerMovePosition(carList);

        return carList.stream()
                .filter(car -> car.getMovePosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }
}

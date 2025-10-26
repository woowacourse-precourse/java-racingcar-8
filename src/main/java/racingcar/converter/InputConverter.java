package racingcar.converter;

import racingcar.domain.Car;

import java.util.List;

public class InputConverter {

    public static List<Car> convertInputToCar(List<String> carNameList) {
        return carNameList.stream().map(Car::new).toList();
    }

    public static int convertRoundInputToNumber(String roundInput) {
        return Integer.parseInt(roundInput);
    }
}

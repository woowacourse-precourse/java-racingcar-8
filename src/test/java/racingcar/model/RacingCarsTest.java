package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.ExceptionMessages;

public class RacingCarsTest {
    @DisplayName("[예외] 하나의 자동차만 들어온 경우")
    @Test
    void handleOnlyOneCar() {
        String[] testCarNameArray = {"pobi"};
        List<String> testCarNameList = Arrays.asList();
        assertThatThrownBy(() -> new RacingCars(testCarNameList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.ONLY_ONE_CAR.get());
    }

    @DisplayName("단독 우승 확인")
    @Test
    void checkSoloWinner() {
        List<String> testCarNameList = Arrays.asList("pobi", "woni", "jun");
        RacingCars racingCars = new RacingCars(testCarNameList);

        List<Car> cars = racingCars.getCarList();
        cars.get(0).moveForward(4);
        cars.get(0).moveForward(9);
        cars.get(1).moveForward(1);
        cars.get(2).moveForward(6);

        List<Car> winners = racingCars.winner();

        assertThat(winners).hasSize(1);
    }

    @DisplayName("공동 우승 확인")
    @Test
    void checkJointWinner() {
        List<String> testCarNameList = Arrays.asList("pobi", "woni", "jun");
        RacingCars racingCars = new RacingCars(testCarNameList);

        List<Car> cars = racingCars.getCarList();
        cars.get(0).moveForward(4);
        cars.get(1).moveForward(1);
        cars.get(2).moveForward(6);

        List<Car> winners = racingCars.winner();

        assertThat(winners).hasSize(2);

    }
}

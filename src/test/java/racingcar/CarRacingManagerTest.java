package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarRacingManagerTest {

    @Test
    void CarRacingManager_생성_시_자동차_이름_리스트를_받아_Cars가_생성된다() {
        List<String> names = List.of("pobi", "woni", "jun");

        CarRacingManager carRacingManager = new CarRacingManager(names);
        List<Car> cars = carRacingManager.getCars();

        Assertions.assertThat(cars).hasSize(3);
        Assertions.assertThat(cars)
                .extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    void CarRacingManager_생성_시_자동차_이름_리스트에_길이가_6글자_이상이_포함된_경우_예외처리가_발생한다() {
        List<String> names = List.of("pobi", "woni", "junpoe", "qwerasdf");

        Assertions.assertThatThrownBy(() -> new CarRacingManager(names))
                .isInstanceOf(IllegalArgumentException.class);
    }



}

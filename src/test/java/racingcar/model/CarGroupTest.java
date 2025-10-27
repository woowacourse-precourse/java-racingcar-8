package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarGroupTest {

    @Test
    void createCars() throws Exception {
        //given
        Car car1 = Car.of("zmz");
        Car car2 = Car.of("hi");
        Car car3 = Car.of("sisi");
        CarGroup carGroup = CarGroup.of(List.of(car1, car2, car3));

        //when
        List<Car> carList = carGroup.asList();

        //then
        assertThat(carList).containsExactly(car1, car2, car3);
    }

    @Test
    @DisplayName("전체 다 움직인다.")
    void moveAll() throws Exception {
        //given
        Car car1 = Car.of("zmz");
        Car car2 = Car.of("hi");
        Car car3 = Car.of("sisi");
        CarGroup carGroup = CarGroup.of(List.of(car1, car2, car3));

        //when
        carGroup.moveAll(() -> true);

        //then
        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(1);
        assertThat(car3.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("가장 많이 움직인 자동차를 리스트에 넣는다")
    void findWinner() throws Exception {
        //given
        Car car1 = Car.of("zmz");
        Car car2 = Car.of("hi");
        Car car3 = Car.of("sisi");
        CarGroup carGroup = CarGroup.of(List.of(car1, car2, car3));

        car2.move(() -> true);

        //when
        List<String> winner = carGroup.findWinner();

        //then
        assertThat(winner.getFirst()).isEqualTo("hi");
    }
}
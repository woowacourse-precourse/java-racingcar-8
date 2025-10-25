package racingcar.repository;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.entity.Car;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarRepositoryTest {


    @Test
    @DisplayName("출발하기 전 모든 자동차가 Map 에 저장되어야 한다.")
    void 출발하기_전_모든_자동차가_Map_에_저장되어야_한다() {

        //given
        CarRepository carRepository = new CarRepository();
        Car carA = new Car("pobi", 0);
        Car carB = new Car("heeun", 0);
        Car carC = new Car("bugati", 0);
        List<Car> cars = List.of(carA, carB, carC);

        //when
        carRepository.saveAll(cars);

        //then
        Assertions.assertThat(carRepository.findCarByName("pobi")).isEqualTo(carA);
        Assertions.assertThat(carRepository.findCarByName("heeun")).isEqualTo(carB);
        Assertions.assertThat(carRepository.findCarByName("bugati")).isEqualTo(carC);

    }

}
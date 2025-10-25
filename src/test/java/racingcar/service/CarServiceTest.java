package racingcar.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.entity.Car;
import racingcar.repository.CarRepository;

import java.util.List;

class CarServiceTest {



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


    @Test
    @DisplayName("자동차가 이동하고 Map에 저장하면 Map에 저장된 자동차의 거리가 1증가한다.")
    void 자동차_이동시_거리_1_증가() {
        //given
        CarRepository carRepository = new CarRepository();
        Car car = new Car("Pobi", 0);
        carRepository.save("Pobi", car);


        //when
        Car findCar = carRepository.findCarByName("Pobi");
        findCar.move();
        carRepository.save("Pobi", findCar);

        //then

        Assertions.assertThat(carRepository.findCarByName("Pobi").getDistance())
                .isEqualTo(1);

    }


    @Test
    @DisplayName("최대거리 자동차들을 Map에서 조회해야 한다.")
    void 최대거리_자동차_조회() {

        //given
        CarRepository carRepository = new CarRepository();
        CarService carService = new CarService(carRepository);
        carRepository.save("Pobi", new Car("Pobi", 6));
        carRepository.save("heeun", new Car("heeun", 2));
        carRepository.save("Bugati", new Car("Bugati", 13));
        carRepository.save("Perrari", new Car("Perrari", 13));


        //when
        List<String> maxDistanceCars = carService.findMaxDistanceCars();
        String result = carService.joinWithNames(maxDistanceCars);


        //then
        Assertions.assertThat(result).isEqualTo("Bugati,Perrari");

    }





}
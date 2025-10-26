package racingcar.domain.repository;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.entity.Car;
import racingcar.domain.repository.RaceRepository;

class CarRepositoryTest {


    @Test
    @DisplayName("CarRepository에서 최대거리를 조회시 최대거리가 조회되어야 한다.")
    void 최대거리를_조회시_최대거리가_조회되어야_한다() {

        //given
        RaceRepository carRepository = new RaceRepository();
        carRepository.save("Pobi", new Car("Pobi", 10));
        carRepository.save("Perrari", new Car("Perrari", 14));
        carRepository.save("Bugati", new Car("Bugati", 20));

        //when
        int maxDistance = carRepository.findMaxDistance();

        //then
        Assertions.assertThat(maxDistance).isEqualTo(20);
    }
  
}
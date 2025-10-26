package racingcar.domain;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.entity.Car;
import java.util.List;
import static org.assertj.core.api.Assertions.*;


class CarFactoryTest {

    @Test
    @DisplayName("자동차 이름 배열로 Car 객체 리스트를 생성한다.")
    void 자동차_이름_배열로_Car_객체_리스트를_생성한다() {

        //given
        String[] names = {"pobi", "heeun", "bugati"};

        //when
        List<Car> cars = CarFactory.makeCars(names);

        //then
        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("heeun");
        assertThat(cars.get(2).getName()).isEqualTo("bugati");
    }


    @Test
    @DisplayName("자동차 초기화 시 거리는 모두 0이다.")
    void 자동차_초기화_시_거리는_모두_0이다() {
        //given
        String[] names = {"pobi", "heeun", "bugati"};

        //when
        List<Car> cars = CarFactory.makeCars(names);

        //then
        assertThat(cars.get(0).getDistance()).isEqualTo(0);
        assertThat(cars.get(1).getDistance()).isEqualTo(0);
        assertThat(cars.get(2).getDistance()).isEqualTo(0);

    }

}
package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RacingService 단위 테스트")
class RacingServiceTest {

    @Test
    @DisplayName("자동차 이름 공백 제거 후 Car 생성")
    void 자동차이름_공백제거_후_Car_생성() {
        RacingService service = new RacingService();
        String[] inputs = {"pobi", " woni ", "jun "};

        Cars cars = service.createCars(inputs);
        List<Car> carList = cars.getCars();

        assertThat(carList).hasSize(3);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
        assertThat(carList.get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("잘못된 이름 입력 시 예외 전파")
    void 잘못된_이름_입력_시_예외_전파() {
        RacingService service = new RacingService();
        String[] inputs = {"valid", "tooLongName"};

        assertThatThrownBy(() -> service.createCars(inputs))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름");
    }
}

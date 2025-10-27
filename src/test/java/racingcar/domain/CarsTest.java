package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CarsTest {

    @Test
    @DisplayName("우승 자동차가 한 대인 경우, 우승자 찾기")
    void 하나_우승자_찾기() {
        // given
        List<String> carNames = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(carNames);

        // when
        List<Car> racingCars = cars.getRacingCars();
        for (int i = 0; i < 3; i++) {
            racingCars.get(0).move();
        }
        for (int i = 0; i < 2; i++) {
            racingCars.get(2).move();
        }
        racingCars.get(1).move();

        // then
        List<String> winners = cars.getWinners();
        assertThat(winners).containsExactlyInAnyOrder("pobi");
    }

    @Test
    @DisplayName("우승 자동차가 여러 대일 경우, 우승자 찾기")
    void 여러_우승자_찾기() {
        // given
        List<String> carNames = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(carNames);

        // when
        List<Car> racingCars = cars.getRacingCars();
        for (int i = 0; i < 3; i++) {
            racingCars.get(0).move();
            racingCars.get(1).move();
        }
        for (int i = 0; i < 2; i++) {
            racingCars.get(2).move();
        }

        // then
        List<String> winners = cars.getWinners();
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    @DisplayName("중복된 자동차 이름이 존재할 경우 예외를 발생시킨다.")
    void 중복_자동차_이름_예외() {
        //given
        List<String> carNames = List.of("pobi", "woni", "pobi");

        // when & then
        assertThatThrownBy(() -> new Cars(carNames))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 경주에 참여하는 자동차가 2대 미만일 경우 예외를 발생시킨다.")
    void 자동차_개수_미만_예외() {
        // given
        List<String> carNames = List.of("pobi");

        // when & then
        assertThatThrownBy(() -> new Cars(carNames))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

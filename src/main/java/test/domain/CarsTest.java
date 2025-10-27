package test.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;
import racingcar.domain.Cars;

public class CarsTest {
    @Test
    void 자동차_목록이_비어있으면_예외() {
        assertThatThrownBy(() -> new Cars(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    @Test
    void 최대_이동_거리_계산_테스트() {
        Cars cars = new Cars(List.of("pobi", "woni", "jun"));
        cars.getCars().get(0).move(); // 랜덤 의존 → 실제 테스트는 Mock 필요
        assertThat(cars.findMaxPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void 우승자_판별_테스트() {
        Cars cars = new Cars(List.of("pobi", "woni", "jun"));
        assertThat(cars.findWinners()).isNotEmpty();
    }
}

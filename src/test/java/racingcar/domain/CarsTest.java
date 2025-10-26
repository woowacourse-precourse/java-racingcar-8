package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @Test
    @DisplayName("모든 자동차의 이동 상태를 문자열로 반환한다")
    void shouldReturnFormattedRoundStatus() {
        Cars cars = new Cars(List.of("pobi", "woni"));
        cars.getCars().get(0).move(5);
        cars.getCars().get(1).move(3);

        List<String> result = cars.getRoundStatus();

        assertThat(result).containsExactly("pobi : -", "woni : ");
    }
}

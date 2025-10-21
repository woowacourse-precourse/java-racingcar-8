package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinnerTest {

    @Test
    @DisplayName("가장 멀리 이동한 자동차를 우승자로 선정한다")
    void singleWinner() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");

        pobi.move(9);
        pobi.move(9);
        woni.move(9);

        Cars cars = new Cars(List.of("pobi", "woni"));

        cars.getCars().get(0).move(9);
        cars.getCars().get(0).move(9);
        cars.getCars().get(1).move(9);

        List<String> winners = cars.getWinners();

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("최댓값이 동일한 자동차가 여러 명일 경우 공동 우승자를 모두 반환한다")
    void multipleWinners() {
        Cars cars = new Cars(List.of("pobi", "jun", "woni"));

        cars.getCars().get(0).move(9);
        cars.getCars().get(0).move(9);
        cars.getCars().get(1).move(9);
        cars.getCars().get(1).move(9);
        cars.getCars().get(2).move(9);

        List<String> winners = cars.getWinners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }

    @Test
    @DisplayName("자동차 목록이 비어 있으면 예외를 던진다")
    void noCars_shouldThrowException() {
        assertThatThrownBy(() -> new Cars(List.of()).getWinners())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 목록이 비어 있습니다.");
    }
}

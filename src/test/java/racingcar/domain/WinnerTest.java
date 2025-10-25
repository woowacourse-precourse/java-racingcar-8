package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinnerTest {

    @Test
    @DisplayName("단독 우승자")
    void singleWinner() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        
        car1.move(4);
        car1.move(4);
        car2.move(4);
        
        Winner winner = new Winner(List.of(car1, car2, car3));
        
        assertThat(winner.getWinnerNames()).containsExactly("pobi");
        assertThat(winner.getDisplayString()).isEqualTo("pobi");
        assertThat(winner.isSingleWinner()).isTrue();
    }

    @Test
    @DisplayName("공동 우승자")
    void multipleWinners() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        
        car1.move(4);
        car1.move(4);
        car2.move(4);
        car2.move(4);
        car3.move(4);
        
        Winner winner = new Winner(List.of(car1, car2, car3));
        
        assertThat(winner.getWinnerNames()).containsExactlyInAnyOrder("pobi", "woni");
        assertThat(winner.getDisplayString()).isEqualTo("pobi, woni");
        assertThat(winner.isSingleWinner()).isFalse();
    }

    @Test
    @DisplayName("모든 자동차가 같은 위치일 때")
    void allCarsAtSamePosition() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        
        Winner winner = new Winner(List.of(car1, car2, car3));
        
        assertThat(winner.getWinnerNames()).containsExactlyInAnyOrder("pobi", "woni", "jun");
        assertThat(winner.getDisplayString()).isEqualTo("pobi, woni, jun");
        assertThat(winner.isSingleWinner()).isFalse();
    }

    @Test
    @DisplayName("빈 자동차 목록으로 우승자 생성 시 예외")
    void createWinnerWithEmptyCars() {
        assertThatThrownBy(() -> new Winner(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록이 비어있습니다.");
    }

    @Test
    @DisplayName("null 자동차 목록으로 우승자 생성 시 예외")
    void createWinnerWithNullCars() {
        assertThatThrownBy(() -> new Winner(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록이 비어있습니다.");
    }
}

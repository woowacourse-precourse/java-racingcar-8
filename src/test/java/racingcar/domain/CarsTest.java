package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {

    @Test
    @DisplayName("중복 이름이면 예외")
    void duplicateName() {
        assertThatThrownBy(() -> Cars.fromNames(List.of("pobi", "pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("우승자 계산(동점 가능, 사전순 정렬)")
    void winners() {
        Car a = new Car("a");
        Car b = new Car("b");
        a.moveIf(true); a.moveIf(true); // 2칸
        b.moveIf(true); b.moveIf(true); // 2칸
        Cars cars = new Cars(List.of(a, b));

        assertThat(cars.winnerNames()).containsExactly("a", "b");
    }
}

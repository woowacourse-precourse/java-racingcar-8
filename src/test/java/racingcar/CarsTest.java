package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarsTest {

    @Test
    @DisplayName("여러 자동차들을 관리할 수 있다")
    void create_cars() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car java = new Car("java");
        Cars cars = new Cars(pobi, woni, java);

        Assertions.assertThat(cars.size()).isEqualTo(3);
    }

    @Test
    @DisplayName("모든 자동차들이 한 번에 전진할 수 있다")
    void cars_moveAll() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car java = new Car("java");
        Cars cars = new Cars(pobi, woni, java);

        cars.moveAll(() -> true);

        Assertions.assertThat(cars.getPositions()).isEqualTo(List.of(1, 1, 1));
    }

    @Test
    @DisplayName("우승자를 찾을 수 있다")
    void getWinners() {
        Car pobi = new Car("pobi", 3);
        Car woni = new Car("woni", 1);
        Car java = new Car("java", 3);
        Cars cars = new Cars(pobi, woni, java);

        List<String> winners = cars.getWinners();

        Assertions.assertThat(winners).containsExactly("pobi", "java");
    }

    @Test
    @DisplayName("파싱한 이름들로 Cars를 생성할 수 있다")
    void from() {
        List<String> names = List.of("pobi", "woni", "java");
        Cars cars = Cars.from(names);

        Assertions.assertThat(cars.size()).isEqualTo(3);
    }
}

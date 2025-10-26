package racingcar.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.policy.MoveStrategy;

public class CarsTest {

    @Test
    void 유효하지_않은_입력_예외() {
        assertThrows(IllegalArgumentException.class, () -> new Cars(null));
        assertThrows(IllegalArgumentException.class, () -> new Cars(List.of()));
    }

    @Test
    void 중복된_자동차_이름_예외() {
        assertThrows(IllegalArgumentException.class, () -> new Cars(Arrays.asList("car", "car")));
    }

    @Test
    void moveAll_항상_전진() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        MoveStrategy alwaysTrue = (Car car) -> true;

        cars.moveAll(alwaysTrue);

        assertThat(cars.asUnmodifiableList()).allMatch(car -> car.getPosition() == 1);
    }

    @Test
    void moveAll_항상_정지() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        MoveStrategy alwaysFalse = (Car car) -> false;

        cars.moveAll(alwaysFalse);

        assertThat(cars.asUnmodifiableList()).allMatch(car -> car.getPosition() == 0);
    }

    @Test
    void moveAll_null_예외() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));

        assertThrows(IllegalArgumentException.class, () -> cars.moveAll(null));
    }

    @Test
    void 우승자_선정_테스트() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni", "bezzi"));
        MoveStrategy moveExceptBezzi = car -> !car.getName().equals("bezzi");

        cars.moveAll(moveExceptBezzi);
        List<String> winners = cars.winners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "wooni");
    }
}

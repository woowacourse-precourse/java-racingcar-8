package racingcar.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import org.junit.jupiter.api.Test;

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
    void 모든_자동차_이동_테스트() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        Predicate<Car> alwaysTrue = c -> true;

        cars.moveAll(alwaysTrue);

        assertThat(cars.asUnmodifiableList()).allMatch(c -> c.getPosition() == 1);
    }

    @Test
    void 이동하지_않는_자동차_테스트() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni"));
        Predicate<Car> alwaysFalse = c -> false;

        cars.moveAll(alwaysFalse);

        assertThat(cars.asUnmodifiableList()).allMatch(c -> c.getPosition() == 0);
    }

    @Test
    void 우승자_선정_테스트() {
        Cars cars = new Cars(Arrays.asList("pobi", "wooni", "bezzi"));
        Predicate<Car> moveExceptBezzi = c -> !c.getName().equals("bezzi");

        cars.moveAll(moveExceptBezzi);
        List<String> winners = cars.winners();

        assertThat(winners).containsExactlyInAnyOrder("pobi", "wooni");
    }
}

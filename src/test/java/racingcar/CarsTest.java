package racingcar;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class CarsTest {

    @Test
    void 자동차_리스트가_정상적으로_생성된다() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        assertThat(cars.getCars()).hasSize(3);
        assertThat(cars.getCars().get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void 우승자가_하나일_때_정상적으로_판별된다() {
        List<String> names = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(names);

        cars.getCars().get(0).move();
        cars.getCars().get(0).move();
        cars.getCars().get(0).move();

        List<String> winners = cars.findWinners();
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    void 공동_우승자가_정상적으로_판별된다() {
        List<String> names = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(names);

        cars.getCars().get(0).move();
        cars.getCars().get(0).move();
        cars.getCars().get(1).move();
        cars.getCars().get(1).move();

        List<String> winners = cars.findWinners();
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }
}

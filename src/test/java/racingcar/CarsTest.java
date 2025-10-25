package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_리스트_생성_테스트() {
        String inputtedNames = "pobi,woni,hani";

        Cars cars = new Cars(inputtedNames);

        assertThat(cars.getCars()).hasSize(3);

        assertThat(cars.getCars())
                .extracting(Car::getName)
                .containsExactly("pobi", "woni", "hani");
    }

    @Test
    void 단독_우승_테스트() {
        Cars cars = new Cars("pobi, woni, hani");

        cars.getCars().get(0).move(MOVING_FORWARD);
        cars.getCars().get(1).move(STOP);
        cars.getCars().get(2).move(STOP);

        assertThat(cars.findWinners()).containsExactly("pobi");
    }

    @Test
    void 공동_우승_테스트() {
        Cars cars = new Cars("pobi, woni, hani");

        cars.getCars().get(0).move(MOVING_FORWARD);
        cars.getCars().get(1).move(MOVING_FORWARD);
        cars.getCars().get(2).move(STOP);

        assertThat(cars.findWinners()).containsExactly("pobi", "woni");
    }

    @Test
    void 자동차가_1대인_경우() {
        Cars cars = new Cars("pobi");

        cars.getCars().getFirst().move(MOVING_FORWARD);

        assertThat(cars.findWinners()).containsExactly("pobi");
    }

    @Test
    void 모든_자동차가_움직이지_않는_경우() {
        Cars cars = new Cars("pobi, woni, hani");

        cars.getCars().get(0).move(STOP);
        cars.getCars().get(1).move(STOP);
        cars.getCars().get(2).move(STOP);

        assertThat(cars.findWinners()).containsExactly("pobi", "woni", "hani");
    }
}

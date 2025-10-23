package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarsTest {

    @Test
    void 자동차_리스트_생성_테스트() {
        String inputtedNames = "pobi,woni,hani";

        Cars cars = new Cars(inputtedNames);

        assertThat(cars.getCars()).hasSize(3);

        assertThat(cars.getCars())
                .extracting(Car::getName)
                .containsExactly("pobi", "woni", "hani");
    }
}

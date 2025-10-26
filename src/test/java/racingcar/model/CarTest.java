package racingcar.model;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 생성시_검증_로직_통과() {
        assertThrows(IllegalArgumentException.class, () ->
                new Car("avante")
        );
    }

    @Test
    void 결과_반환_형식(){
        Car car = new Car("pobi");
        car.move();
        car.move();
        assertThat(car.getResult())
                .isEqualTo("pobi : --");
    }

}
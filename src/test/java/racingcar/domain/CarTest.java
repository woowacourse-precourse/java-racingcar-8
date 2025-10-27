package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 자동차_전진(){
        //given
        Car given = new Car("Test");
        //when
        given.moveForward();
        //then
        Assertions.assertThat(given.getPosition()).isEqualTo(1);
    }
}
package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_객체_생성_확인() {
        assertThat(new Car(new CarName("hwan2"))).isNotNull();
    }

}

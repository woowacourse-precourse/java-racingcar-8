package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {
    @Test
    void 자동차_생성() {
        // given
        Name name = new Name("pobi");
        Position position = new Position(1);

        // when
        Car car = new Car(name, position);

        // then
        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getName().value()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(position);
        assertThat(car.getPosition().value()).isEqualTo(1);
    }
}

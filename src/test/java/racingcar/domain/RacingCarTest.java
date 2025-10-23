package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class RacingCarTest {

    @Test
    void move() {
        RacingCar pobi = new RacingCar("Pobi");

        pobi.move(0);
        pobi.move(4);
        pobi.move(9);

        // 어떻게 검증하지??
    }

    @Test
    void compareTo() {
        RacingCar pobi = new RacingCar("Pobi");
        RacingCar woni = new RacingCar("woni");
        RacingCar jun = new RacingCar("jun");
        RacingCar crong = new RacingCar("crong");

        pobi.move(4);
        pobi.move(4);
        pobi.move(4);
        jun.move(4);

        assertThat(pobi.compareTo(jun)).isGreaterThan(0);
        assertThat(pobi.compareTo(woni)).isGreaterThan(0);

        assertThat(jun.compareTo(pobi)).isLessThan(0);
        assertThat(jun.compareTo(woni)).isGreaterThan(0);

        assertThat(woni.compareTo(pobi)).isLessThan(0);
        assertThat(woni.compareTo(jun)).isLessThan(0);

        assertThat(crong.compareTo(woni)).isEqualTo(0);
    }

    @Test
    void racingCar() {
        assertDoesNotThrow(() -> new RacingCar("Pobi"));
    }

    @Test
    void racingCar_Fail() {
        assertThatThrownBy(() -> new RacingCar("PPPobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 1자 이상 5자 이하여야 합니다");
    }

}
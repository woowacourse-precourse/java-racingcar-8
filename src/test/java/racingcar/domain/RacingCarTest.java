package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.dto.CarStatusDto;
import racingcar.domain.number.MoveNumberGenerator;
import racingcar.domain.number.StopNumberGenerator;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class RacingCarTest {

    private final StopNumberGenerator stopNumberGenerator = new StopNumberGenerator();
    private final MoveNumberGenerator moveNumberGenerator = new MoveNumberGenerator();


    @Test
    void move() {
        RacingCar pobi = new RacingCar("Pobi");

        pobi.move(stopNumberGenerator.generateNumber());
        pobi.move(moveNumberGenerator.generateNumber());

        // 어떻게 검증하지??
    }

    @Test
    void getCarStatusDto() {
        RacingCar pobi = new RacingCar("Pobi");

        CarStatusDto carStatusDto = pobi.getCarStatusDto();

        assertThat(carStatusDto.carName()).isEqualTo("Pobi");
        assertThat(carStatusDto.position()).isEqualTo(0);
    }

    @Test
    void compareTo() {
        RacingCar pobi = new RacingCar("Pobi");
        RacingCar woni = new RacingCar("woni");
        RacingCar jun = new RacingCar("jun");
        RacingCar crong = new RacingCar("crong");

        pobi.move(moveNumberGenerator.generateNumber());
        pobi.move(moveNumberGenerator.generateNumber());
        pobi.move(moveNumberGenerator.generateNumber());
        jun.move(moveNumberGenerator.generateNumber());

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
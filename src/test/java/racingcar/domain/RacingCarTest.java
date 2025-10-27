package racingcar.domain;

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
    void move_MoveSuccess() {
        RacingCar pobi = new RacingCar("Pobi");

        pobi.move(moveNumberGenerator.generateNumber());

        assertThat(pobi.getPosition().position()).isEqualTo(1);
    }

    @Test
    void move_MoveFail() {
        RacingCar pobi = new RacingCar("Pobi");

        pobi.move(stopNumberGenerator.generateNumber());

        assertThat(pobi.getPosition().position()).isEqualTo(0);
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

        // Pobi: 3칸, jun: 1칸, woni: 0칸, crong: 0칸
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
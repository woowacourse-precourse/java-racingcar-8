package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.dto.CarStatusDto;
import racingcar.domain.number.MoveNumberGenerator;
import racingcar.domain.number.NumberGenerator;
import racingcar.domain.number.RandomNumberGenerator;
import racingcar.domain.number.StopNumberGenerator;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.*;

class RacingCarsTest {

    private RacingCars racingCarsMove;
    private RacingCars racingCarsStop;


    @BeforeEach
    void setUp() {
        racingCarsMove = new RacingCars(
                List.of("Pobi", "woni", "jun"), new MoveNumberGenerator()
        );

        racingCarsStop = new RacingCars(
                List.of("Pobi", "woni", "jun"), new StopNumberGenerator()
        );
    }

    @Test
    void racingCars_FailLongName() {
        List<String> longCarNames = List.of("PobiPobi", "woni", "jun");

        assertThatThrownBy(() -> new RacingCars(longCarNames, new StopNumberGenerator()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 1자 이상 5자 이하여야 합니다");
    }

    @Test
    void racingCars_Duplicate() {
        List<String> duplicateCarNames = List.of("Pobi", "Pobi");

        assertThatThrownBy(() -> new RacingCars(duplicateCarNames, new StopNumberGenerator()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 중복을 허용하지 않습니다");
    }

    @Test
    void moveAll_Move() {
        racingCarsMove.moveAll();

        List<CarStatusDto> allCarStatusDto = racingCarsMove.getAllCarStatusDto();

        assertThat(allCarStatusDto)
                .extracting(CarStatusDto::position)
                .containsExactly(1, 1, 1);
    }

    @Test
    void moveAll_Stop() {
        racingCarsStop.moveAll();

        List<CarStatusDto> allCarStatusDto = racingCarsStop.getAllCarStatusDto();

        assertThat(allCarStatusDto)
                .hasSize(3)
                .extracting(CarStatusDto::position)
                .containsExactly(0, 0, 0);
    }

    @Test
    void getAllCarStatusDto() {
        List<CarStatusDto> allCarStatusDto = racingCarsStop.getAllCarStatusDto();

        assertThat(allCarStatusDto)
                .hasSize(3)
                .extracting(CarStatusDto::carName, CarStatusDto::position)
                .containsExactly(
                        tuple("Pobi", 0),
                        tuple("woni", 0),
                        tuple("jun", 0)
                );
    }
}
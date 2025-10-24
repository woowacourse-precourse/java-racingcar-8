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
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.*;

class RacingCarsTest {

    private RacingCars racingCarsMove;
    private RacingCars racingCarsStop;


    @BeforeEach
    void setUp() {
        racingCarsMove = new RacingCars(
                List.of(new RacingCar("Pobi"), new RacingCar("woni"), new RacingCar("jun")), new MoveNumberGenerator()
        );

        racingCarsStop = new RacingCars(
                List.of(new RacingCar("Pobi"), new RacingCar("woni"), new RacingCar("jun")), new StopNumberGenerator()
        );
    }

   @Test
   void racingCars() {
        List<RacingCar> mutableList = new ArrayList<>();
        mutableList.add(new RacingCar("Pobi"));
        mutableList.add(new RacingCar("woni"));

       int expectedSize = mutableList.size();

       RacingCars racingCars = new RacingCars(mutableList, new StopNumberGenerator());
       mutableList.add(new RacingCar("jun"));

       assertThat(racingCars.getAllCarStatusDto())
               .hasSize(expectedSize);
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
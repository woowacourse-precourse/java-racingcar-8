package racingcar.Service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.Domain.RacingCar;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class InputValidationTest {

    @Test
    void racingCarInputValidationChecksRacingCarNumbers() {
        //given
        List<RacingCar> racingCarList = new ArrayList<>();
        RacingCar racingCar = new RacingCar("woowa");
        racingCarList.add(racingCar);
        //when
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> InputValidation.racingCarInputValidation(racingCarList));
        //then
        assertThat(e.getMessage()).isEqualTo("자동차는 2대 이상이어야 합니다.");
    }

    @Test
    void racingCarInputValidationChecksRacingCarNames() {
        //given
        List<RacingCar> racingCarList = new ArrayList<>();
        RacingCar racingCar1 = new RacingCar("woowabrothers");
        RacingCar racingCar2 = new RacingCar("woowa");

        racingCarList.add(racingCar1);
        racingCarList.add(racingCar2);
        //when
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> InputValidation.racingCarInputValidation(racingCarList));
        //then
        assertThat(e.getMessage()).isEqualTo("차량의 이름은 5자 이하여야 합니다.");
    }

    @Test
    void checkIsEmpty() {
        //given
        String racingCarNames = "";
        //when
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> InputValidation.checkIsEmpty(racingCarNames));
        //then
        assertThat(e.getMessage()).isEqualTo("입력이 없습니다.");
    }

    @Test
    void checkGameNumbers() {
        //given
        int gameNumbers = 0;
        //when
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> InputValidation.checkGameNumbers(gameNumbers));
        //then
        assertThat(e.getMessage()).isEqualTo("게임 횟수는 1 이상이어야 합니다.");
    }
}
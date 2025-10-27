package racingcar.View;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.Domain.RacingCar;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class OutputViewTest {

    @Test
    void outputEachGame() {
        //given
        List<RacingCar> racingCarList = new ArrayList<>();

        RacingCar racingCar1 = new RacingCar("woo");
        racingCar1.increaseCarPosition();
        racingCar1.increaseCarPosition();

        RacingCar racingCar2 = new RacingCar("wa");
        racingCar2.increaseCarPosition();

        racingCarList.add(racingCar1);
        racingCarList.add(racingCar2);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        //when
        OutputView.outputEachGame(racingCarList);
        //then
        String printed = outContent.toString().trim();
        assertThat(printed).contains("woo : --", "wa : -");

        System.setOut(System.out);
    }

    @Test
    void outputWinners() {
        //given
        List<RacingCar> winnerList = new ArrayList<>();

        RacingCar winner1 = new RacingCar("woo");
        RacingCar winner2 = new RacingCar("wa");

        winnerList.add(winner1);
        winnerList.add(winner2);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        //when
        OutputView.outputWinners(winnerList);
        //then
        String printed = outContent.toString().trim();
        assertThat(printed).isEqualTo("최종 우승자 : woo, wa");

        System.setOut(System.out);
    }
}
package racingcar.Service;

import camp.nextstep.edu.missionutils.Randoms;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.Domain.RacingCar;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarServiceTest {
    CarService carService = new CarService();

    @Test
    void getRandomNumber() {
        //given
        //when
        int randomNumber = Randoms.pickNumberInRange(1, 9);
        //then
        assertThat(randomNumber).isBetween(1,9);
    }

    @Test
    void moveCarPosition() {
        //given
        RacingCar racingCar = new RacingCar("woowa");
        //when
        racingCar.increaseCarPosition();
        //then
        assertThat(racingCar.getCarPosition()).isEqualTo(1);
    }

    @Test
    void parseCarNames() {
        //given
        String racingCarNames = "woo,wa,brothers";
        //when
        String[] parsedCarNames = carService.parseCarNames(racingCarNames);
        //then
        assertThat(parsedCarNames).containsExactly("woo", "wa", "brothers");
    }

    @Test
    void createRacingCars() {
        //given
        String racingCarNames = "woo,wa,brothers";
        RacingCar racingCar1 = new RacingCar("woo");
        RacingCar racingCar2 = new RacingCar("wa");
        RacingCar racingCar3 = new RacingCar("brothers");
        //when
        carService.createRacingCars(racingCarNames);
        //then
        assertThat(carService.getRacingCarList().stream()
                .map(RacingCar::getRacingCarName).toList()).containsExactlyInAnyOrder("woo","wa","brothers") ;
    }

    @Test
    void doCarRace() {
        //given
        carService.createRacingCar("woo,wa,brothers");
        //when
        carService.doCarRace(carService.getRacingCarList());
        carService.doCarRace(carService.getRacingCarList());
        carService.doCarRace(carService.getRacingCarList());
        carService.doCarRace(carService.getRacingCarList());
        carService.doCarRace(carService.getRacingCarList());    //5번 진행하여 모든 차가 움직이지 않는 확률 낮춤
        //then
        assertThat(carService.getRacingCarList().stream()
                .map(RacingCar::getCarPosition)).isNotSameAs(0);
    }

    @Test
    void getWinner() {
        //given
        List<RacingCar> racingCarList = new ArrayList<>();
        RacingCar racingCar1 = new RacingCar("woo");
        RacingCar racingCar2 = new RacingCar("wa");
        RacingCar racingCar3 = new RacingCar("brothers");

        racingCar1.increaseCarPosition();
        racingCar2.increaseCarPosition();
        racingCarList.add(racingCar1);
        racingCarList.add(racingCar2);
        racingCarList.add(racingCar3);
        //when
        List<RacingCar> winner = carService.getWinner(racingCarList);
        //then
        assertThat(winner).containsExactlyInAnyOrder(racingCar1, racingCar2);
    }
}
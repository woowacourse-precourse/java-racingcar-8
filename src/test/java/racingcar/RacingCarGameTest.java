package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.car.Car;
import racingcar.game.RacingCarGame;

class RacingCarGameTest {
    @Test
    void 우승자_찾기_테스트(){
        List<Car> cars = new ArrayList<>();
        Car pobi = Car.create("pobi");
        Car woni = Car.create("woni");
        Car som = Car.create("som");
        pobi.move();
        woni.move();

        cars.add(pobi);
        cars.add(woni);
        cars.add(som);

        RacingCarGame racingCarGame = new RacingCarGame(cars);

        List<String> winners = racingCarGame.findWinners();
        assertEquals(2, winners.size());
    }

}
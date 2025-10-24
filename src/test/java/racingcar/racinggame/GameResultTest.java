package racingcar.racinggame;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.racinggame.helper.TestRacingCarsFactory;

class GameResultTest {

    @Test
    void 우승자추출() {
        List<RacingCar> cars = TestRacingCarsFactory.createRacingCars(2, 5, 7, 7);
        RacingCars racingCars = new RacingCars(cars);
        GameResult gameResult = new GameResult();
        gameResult.addSnapShot(racingCars.toSnapShot());

        List<RacingCar> result = gameResult.winer();

        List<RacingCar> expected = cars.stream().filter(car -> car.getPosition() == 7).toList();
        assertThat(result).containsAll(expected);
    }
}
package racingcar.service;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.domain.NameParser;
import racingcar.domain.RacingGame;

public class RacingGameService {
    public List<Car> createCars(String namesInput) {
        List<String> names = NameParser.parseNames(namesInput);

        return names.stream()
                .map(Car::new).toList();
    }
    public RacingGame createGame(String namesInput, int count) {
        List<Car> cars = createCars(namesInput);
        return new RacingGame(cars, count);
    }

    public void playGame(RacingGame racingGame) {
        racingGame.play();
    }

    public List<String> getWinners(RacingGame racingGame) {
        return racingGame.getWinners();
    }
}

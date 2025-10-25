package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.Engine;
import racingcar.domain.FixedLengthTrack;

public class RaceDirector {

    public RaceResult runRace(List<String> carNames, Engine engine, int attempts, int trackLength) {

        List<Car> cars = createCars(carNames, engine);
        RacingGame game = new RacingGame(cars, new FixedLengthTrack(trackLength), attempts);

        game.ready();
        game.play();

        List<RacingGame.LapSnapshotGroup> timeline = game.getHistory();
        List<String> winners = game.getWinners();

        return new RaceResult(timeline, winners);
    }


    private List<Car> createCars(List<String> names, Engine enginePrototype) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name, enginePrototype));
        }
        return cars;
    }
}

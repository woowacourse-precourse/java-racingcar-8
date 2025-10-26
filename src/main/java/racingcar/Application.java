package racingcar;

import racingcar.car.Cars;
import racingcar.move.*;
import racingcar.consoleIO.InputView;
import racingcar.race.Race;

public class Application {
    public static void main(String[] args) {
        String inputCarNames = InputView.inputCarNames();
        String raceCountInput = InputView.inputRaceCount();

        Move move = new MoveForward();
        Cars cars = new Cars(move);
        Race race = new Race(raceCountInput);

        cars.createCars(inputCarNames);
        race.racing(cars);
        race.showWinners();
    }
}



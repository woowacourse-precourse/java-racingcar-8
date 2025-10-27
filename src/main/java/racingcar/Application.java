package racingcar;

import racingcar.car.Cars;
import racingcar.move.*;
import racingcar.consoleIO.InputView;
import racingcar.race.Race;

public class Application {
    public static void main(String[] args) {
        String carNamesInput = InputView.inputCarNames();
        String raceCountInput = InputView.inputRaceCount();

        Move move = new MoveForward();
        Cars cars = new Cars(move);
        Race race = new Race(raceCountInput, cars);

        cars.createCars(carNamesInput);
        race.racing();
        race.showWinners();
    }
}



package racingcar;

import racingcar.controller.RaceController;
import racingcar.io.Input;

public class Application {

    public static void main(String[] args) {
        RaceController raceController = new RaceController();

        String cars = Input.Start();
        String rab = Input.TryTime();

        raceController.race(cars, rab);
    }
}

package racingcar.controller;

import racingcar.view.CarsOutputView;

public class ControllerFactory {
    public static RacingCarController createController() {
        return new RacingCarController(
                new CarsOutputView()
        );
    }
}

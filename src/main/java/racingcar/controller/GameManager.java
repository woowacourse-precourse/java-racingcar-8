package racingcar.controller;

import racingcar.domain.car.CarFactory;
import racingcar.view.ApplicationView;

public class GameManager {

    private final ApplicationView view;
    private final CarFactory carFactory;

    public GameManager(ApplicationView view, CarFactory carFactory) {
        this.view = view;
        this.carFactory = carFactory;
    }

}

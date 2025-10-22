package racingcar.service;

import racingcar.dto.Cars;
import racingcar.model.Car;

public class RacingGameService {

    private final int LEAST_MOVE_NUMBER = 4;
    private final int MAX_MOVE_NUMBER = 9;

    private final NumberGenerateService numberGenerateService;

    public RacingGameService() {
        this.numberGenerateService = new NumberGenerateService();
    }

    public void executeRound(Cars cars) {
        for (Car car : cars) {
            int number = numberGenerateService.generateNumber();
            if (number >= LEAST_MOVE_NUMBER && number <= MAX_MOVE_NUMBER) {
                car.increasePosition();
            }
        }
    }
}

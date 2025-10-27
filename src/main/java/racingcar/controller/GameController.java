package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.CarFactory;
import racingcar.domain.Race;
import racingcar.view.IOHandler;

import java.util.List;

/**
 * 자동차 경주 게임의 전체적인 흐름을 제어하는 컨트롤러.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class GameController {

    private final IOHandler ioHandler;
    private final CarFactory carFactory;

    public GameController(IOHandler ioHandler, CarFactory carFactory) {
        this.ioHandler = ioHandler;
        this.carFactory = carFactory;
    }

    public void run() {
        List<Car> cars = carFactory.createCarsFromNames(ioHandler.readCarNames());
        int rounds = parseRounds(ioHandler.readRounds());
        Race race = new Race(cars, rounds, 4);

        ioHandler.printResultsHeader();
        for (int i = 0; i < rounds; i++) {
            race.runRound();
            ioHandler.printRoundResult(race.getCars());
        }

        List<Car> winners = race.findWinners();
        ioHandler.printWinners(winners);
    }

    private int parseRounds(String roundsInput) {
        try {
            return Integer.parseInt(roundsInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}

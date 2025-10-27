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

    /**
     * 자동차 경주 게임을 시작하고 전체 흐름을 제어한다.
     */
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

    /**
     * 사용자로부터 입력받은 시도 횟수 문자열을 정수로 변환한다.
     *
     * @param roundsInput 사용자가 입력한 시도 횟수
     * @return 정수로 변환된 시도 횟수
     * @throws IllegalArgumentException 입력값이 정수가 아닐 경우
     */
    private int parseRounds(String roundsInput) {
        try {
            return Integer.parseInt(roundsInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}

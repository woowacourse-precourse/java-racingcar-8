package racingcar.domain;

import java.util.Arrays;
import java.util.List;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarFactory;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.RaceRound;
import racingcar.domain.race.WinnerSelector;
import racingcar.domain.support.NumberGenerator;
import racingcar.external.InputView;
import racingcar.external.ResultView;

public class RacingGame {
    private final InputView inputView;
    private final ResultView resultView;
    private final CarFactory carFactory;
    private final RaceRound raceRound;
    private final WinnerSelector winnerSelector;
    private final NumberGenerator generator;

    public RacingGame(InputView iv, ResultView rv, CarFactory cf,
                      RaceRound rr, WinnerSelector ws, NumberGenerator gen) {
        this.inputView = iv;
        this.resultView = rv;
        this.carFactory = cf;
        this.raceRound = rr;
        this.winnerSelector = ws;
        this.generator = gen;
    }

    public void run() {
        String nameLine = inputView.readNames();
        int tryCount = inputView.readTryCount();

        List<Car> cars = carFactory.fromCarNames(List.of(nameLine.split(",")));
        RaceResult result = playGame(cars, tryCount);

        announceWinners(result);
    }

    private RaceResult playGame(List<Car> cars, int tryCount) {
        RaceResult result = new RaceResult();
        resultView.printHeader();

        for (int i = 0; i < tryCount; i++) {
            raceRound.runOneRound(cars, generator);
            result.recordRound(cars);                               // 라운드 기록
            resultView.printRoundBlock(result.rounds().getLast());  // 라운드 출력
        }
        return result;
    }

    private void announceWinners(RaceResult result) {
        List<String> winners = winnerSelector.selectWinners(result);
        resultView.printWinners(winners);
    }
}

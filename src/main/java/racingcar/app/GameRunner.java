package racingcar.app;

import racingcar.domain.*;
import racingcar.ui.*;
import racingcar.ui.input.CountParser;
import racingcar.ui.input.NamesParser;

import java.util.List;

public final class GameRunner {
    private final MovePolicy policy;

    public GameRunner(MovePolicy policy) {
        this.policy = policy;
    }

    public void run() {
        String rawNames = InputView.readNames();
        List<String> nameTokens = NamesParser.parseCommaSeparated(rawNames);
        List<CarName> names = nameTokens.stream().map(CarName::of).toList();
        List<Car> cars = names.stream().map(Car::of).toList();

        String rawCount = InputView.readTryCount();
        int intCount = CountParser.parseIntStrict(rawCount);
        AttemptCount tryCount = AttemptCount.of(intCount);

        Race race = new Race(cars);

        OutputView.printHeader();
        for (int i = 0; i < tryCount.value(); i++) {
            race.round(policy);
            OutputView.printRound(race.carsView());
        }

        List<String> winners = WinnerFinder.winnerNames(race.carsView());
        OutputView.printWinners(winners);
    }
}

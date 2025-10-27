package racingcar;

import racingcar.domain.*;
import racingcar.view.*;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        var names = InputView.readNames();
        int tries = InputView.readTries();
        var cars = new Cars(names.stream().map(Car::new).collect(Collectors.toList()));
        var race = new Race(cars, tries, new RandomMoveStrategy());

        OutputView.printHeader();
        race.playEachRound(OutputView::printRound);
        OutputView.printWinners(race.winners());
    }
}
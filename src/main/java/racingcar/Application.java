package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Race;
import racingcar.view.IOView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<String> names = IOView.readCarNames();
            int attempts = IOView.readAttemptCount();

            Race race = new Race(names);
            IOView.printStart();

            for (int i = 0; i < attempts; i++) {
                race.playOneRound();
                IOView.printRound(race.getCars());
            }

            IOView.printWinners(race.findWinners());
        } finally {
            Console.close();
        }
    }
}

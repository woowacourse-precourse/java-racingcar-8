package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.RacingGame;
import racingcar.util.RacingCarNameValidator;
import racingcar.util.RoundValidator;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            InputView.printRacingCarNamesInputPrompt();
            List<String> names = List.of(Console.readLine().split(","));

            RacingCarNameValidator.validate(names);

            InputView.printRoundInputPrompt();
            String round = Console.readLine();

            RoundValidator.validate(round);

            RacingGame racingGame = new RacingGame(names);
            racingGame.run(Integer.parseInt(round));
        } finally {
            Console.close();
        }
    }
}

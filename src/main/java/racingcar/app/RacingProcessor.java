package racingcar.app;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.Game;
import racingcar.io.ConsoleIO;
import racingcar.io.input.InputParser;
import racingcar.io.input.InputValidator;
import racingcar.io.output.OutputPresenter;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;

public class RacingProcessor {

    public static final String NAME_INPUT_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String TRIES_INPUT_PROMPT = "시도할 회수는 몇 회인가요?";

    public static void run(
            ConsoleIO io,
            NumberGenerator numberGenerator,
            MovePolicy movePolicy
    ) {
        String namesRaw = io.promptLine(NAME_INPUT_PROMPT);
        List<String> names = InputParser.parseNames(namesRaw);
        InputValidator.validateNames(names);

        String triesRaw = io.promptLine(TRIES_INPUT_PROMPT);
        int tries = InputValidator.validateTries(triesRaw);

        List<Car> cars = names.stream().map(Car::new).toList();
        Game game = new Game(cars, numberGenerator, movePolicy);

        io.println(OutputPresenter.header());
        for (int i = 0; i < tries; i++) {
            game.play();
            io.println(OutputPresenter.round(game.snapshot()));
        }
        io.println(OutputPresenter.winners(game.winners()));
    }
}

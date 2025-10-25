package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.input.CarNamesInputParser;
import racingcar.input.CarNamesInputReader;
import racingcar.input.TryCountInputParser;
import racingcar.input.TryCountInputReader;

public class RacingCarMain {

    private final CarNamesInputReader carNamesInputReader;
    private final CarNamesInputParser carNamesInputParser;
    private final TryCountInputReader tryCountInputReader;
    private final TryCountInputParser tryCountInputParser;
    private final RacingGame racingGame;


    public RacingCarMain() {
        carNamesInputReader = new CarNamesInputReader();
        carNamesInputParser = new CarNamesInputParser();
        tryCountInputReader = new TryCountInputReader();
        tryCountInputParser = new TryCountInputParser();
        racingGame = new RacingGame();
    }

    public void run() {

        String carNamesRaw = carNamesInputReader.read();
        Cars cars = carNamesInputParser.parse(carNamesRaw);

        String tryCountRaw = tryCountInputReader.read();
        Integer tryCount = tryCountInputParser.parse(tryCountRaw);

        racingGame.play(cars, tryCount);

    }
}

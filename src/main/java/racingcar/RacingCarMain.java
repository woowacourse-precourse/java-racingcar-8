package racingcar;

import racingcar.domain.Cars;
import racingcar.input.CarNamesInputParser;
import racingcar.input.CarNamesInputReader;
import racingcar.input.TryCountInputParser;
import racingcar.input.TryCountInputReader;

public class RacingCarMain {

    private final CarNamesInputReader carNamesInputReader;
    private final CarNamesInputParser carNamesInputParser;
    private final TryCountInputReader tryCountInputReader;
    private final TryCountInputParser tryCountInputParser;


    public RacingCarMain() {
        carNamesInputReader = new CarNamesInputReader();
        carNamesInputParser = new CarNamesInputParser();
        tryCountInputReader = new TryCountInputReader();
        tryCountInputParser = new TryCountInputParser();
    }

    public void run() {
        String carNamesRaw = carNamesInputReader.read();
        Cars cars = carNamesInputParser.parse(carNamesRaw);
        String tryCountRaw = tryCountInputReader.read();
        Integer tryCount = tryCountInputParser.parse(tryCountRaw);

    }
}

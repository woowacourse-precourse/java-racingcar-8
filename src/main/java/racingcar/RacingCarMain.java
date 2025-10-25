package racingcar;

import racingcar.domain.Cars;
import racingcar.input.CarNamesInputParser;
import racingcar.input.CarNamesInputReader;

public class RacingCarMain {

    private final CarNamesInputReader carNamesInputReader;
    private final CarNamesInputParser carNamesInputParser;


    public RacingCarMain() {
        carNamesInputReader = new CarNamesInputReader();
        carNamesInputParser = new CarNamesInputParser();

    }

    public void run() {
        String carNamesInputRaw = carNamesInputReader.read();
        Cars cars = carNamesInputParser.parse(carNamesInputRaw);
        
    }
}

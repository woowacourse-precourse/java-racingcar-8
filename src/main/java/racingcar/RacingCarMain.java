package racingcar;

import racingcar.input.CarNamesInputReader;

public class RacingCarMain {

    private final CarNamesInputReader carNamesInputReader = new CarNamesInputReader();
    
    public void run() {
        String carNamesInputRaw = carNamesInputReader.read();

    }
}

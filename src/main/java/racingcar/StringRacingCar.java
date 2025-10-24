package racingcar;

import java.util.List;

public class StringRacingCar {
    public int validateInputs(String inputNames, String inputTryCount) {

        List<String> names = new ValidateNames().parse(inputNames);
        int tryCount = new ValidateTryCount().parse(inputTryCount);
        return 0;
    }
}

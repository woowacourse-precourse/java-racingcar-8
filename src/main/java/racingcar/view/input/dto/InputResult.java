package racingcar.view.input.dto;

import java.util.List;

public class InputResult {
    private final List<String> carNames;
    private final int tryCount;

    public InputResult(List<String> carNames, int tryCount) {
        this.carNames = carNames;
        this.tryCount = tryCount;
    }

    public List<String> getCarNames() {
        return carNames;
    }

    public int getTryCount() {
        return tryCount;
    }
}

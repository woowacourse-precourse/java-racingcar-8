package racingcar.input;

import java.util.List;

public class ParsedInput {
    private final List<String> carNames;
    private final int tryCount;

    public ParsedInput(List<String> carNames, int tryCount) {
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

package racingcar;

import java.util.List;

public class Validator {
    public void tryCountvalidate(String tryCount) {
        if (!tryCount.matches("[1-9]\\d*")) {
            throw new IllegalArgumentException();
        }
    }

    public void nameLengthvalidate(List<String> carNames) {
        for (String carName : carNames) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException();
            }
        }
    }
}

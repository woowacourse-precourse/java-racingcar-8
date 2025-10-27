package racingcar.ui;

import racingcar.domain.input.Input;
import racingcar.domain.input.TryCount;

public interface InputView {
    Input readCarNames();
    TryCount readTryCount();
}


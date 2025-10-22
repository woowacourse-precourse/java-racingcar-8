package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class RacingInputView implements InputView {
    @Override
    public String readCarNames() {
        return Console.readLine();
    }
}

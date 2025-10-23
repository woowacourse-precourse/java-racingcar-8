package racingcar.presentation.view;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputView implements InputView {
    @Override
    public String getCarNames() {
        return readLine();
    }

    @Override
    public String getRoundCount() {
        return readLine();
    }

    private String readLine(){
        return Console.readLine();
    }
}

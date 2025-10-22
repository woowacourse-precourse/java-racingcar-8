package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class RacingInputView implements InputView {
    @Override
    public String readCarNames() {
        return Console.readLine();
    }

    @Override
    public int readForwardCount() {
        String forwardCount = Console.readLine();

        return Integer.parseInt(forwardCount);
    }

    @Override
    public void close() {
        Console.close();
    }
}

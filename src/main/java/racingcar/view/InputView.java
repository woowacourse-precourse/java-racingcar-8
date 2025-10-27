package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private InputView() {}

    public static String read(String message) {
        OutputView.print(message);
        return Console.readLine();
    }
}

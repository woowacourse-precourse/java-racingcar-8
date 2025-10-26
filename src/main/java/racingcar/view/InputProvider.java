package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputProvider {
    public String readLine() {
        return Console.readLine();
    }

    public void close() {
        Console.close();
    }
}

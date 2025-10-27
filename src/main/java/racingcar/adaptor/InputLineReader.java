package racingcar.adaptor;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class InputLineReader {

    public InputLine read() {
        String value = readLine();
        return new InputLine(value);
    }

    private String readLine() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}

package racingcar.consoleIO;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;
import racingcar.enums.Hint;

public class ConsoleInputUtils {

    public static String readInputWithHint(Hint hint) {
        ConsoleOutputUtils.println(hint);
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("아무 값도 입력되지 않았습니다.");
        }
    }

}

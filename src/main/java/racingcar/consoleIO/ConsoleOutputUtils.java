package racingcar.consoleIO;

import racingcar.enums.Hint;

public class ConsoleOutputUtils {

    public static void print(Object obj) {
        System.out.print(obj.toString());
    }

    public static void println(Object obj) {
        System.out.println(obj.toString());
    }

    public static void printWithHint(Hint hint, Object obj) {
        System.out.print(hint.toString() + obj);
    }

}

package racingcar.view;

public class OutputView {

    private OutputView() {}

    public static void print(String message) {
        System.out.println(message);
    }

    public static void printWithoutNewline(String message) {
        System.out.print(message);
    }
}

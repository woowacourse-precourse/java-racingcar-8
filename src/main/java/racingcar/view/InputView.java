package racingcar.view;

import java.util.Scanner;

public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {}

    public static String read(String message) {
        System.out.print(message);
        return SCANNER.nextLine();
    }
}

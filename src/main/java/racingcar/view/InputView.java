package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String DELIMITER = ",";

    public String readCarNames() {
        return Console.readLine();
    }

    public String[] splitCarNames(String input) {
        String[] names = input.split(DELIMITER);
        return trimAll(names);
    }

    private String[] trimAll(String[] names) {
        String[] trimmedNames = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            trimmedNames[i] = names[i].trim();
        }
        return trimmedNames;
    }

    public int readRoundCount() {
        return Integer.parseInt(Console.readLine());
    }
}

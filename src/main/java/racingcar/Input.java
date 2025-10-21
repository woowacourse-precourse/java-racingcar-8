package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;

public class Input {

    private final String INPUT_REGEX = " ";
    private static boolean isValidRegex(String in){
        //TODO: check if the given string has valid regex
    }
    private static ArrayList<String> parser(String in){
        //TODO: do parsing and save to an arraylist
    }

    public static ArrayList<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String in = Console.readLine();
        if(!isValidRegex(in)) throw new IllegalArgumentException();
        return parser(in);
    }

    public static int getAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String in = Console.readLine();
        int attempts;
        try {
            attempts = Integer.parseInt(in);
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException(); //
        }

        return attempts;
    }
}

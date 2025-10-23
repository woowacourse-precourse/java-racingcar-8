package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");

        String input = Console.readLine();

        String[] carNames = splitCarNames(input);
    }

    private static String[] splitCarNames(String input) {
        String[] names = input.split(",");
        String[] trimmedNames = Arrays.stream(names).map(String::trim).toArray(String[]::new);

        for (String name : trimmedNames) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
            }
        }

        return trimmedNames;
    }
}

package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static class CarNames {

        public static List<String> splitCarNames(String input) {

            return Arrays.asList(input.split(","));
        }
    }

    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String line = Console.readLine();

        List<String> carnames = CarNames.splitCarNames(line);

    }
}

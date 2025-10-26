package racingcar.input;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class CarNamesInputHandler {

    public List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String input = Console.readLine();

        return splitCarNames(input);

    }

    public List<String> splitCarNames(String input) {

        // split(",")으로 자동차의 이름을 분리하고 trim()으로 공백을 제거
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }
}

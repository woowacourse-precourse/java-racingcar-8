package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public static List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉽표(,) 기준으로 구분");
        String input = Console.readLine();

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();

        return names;
    }
}

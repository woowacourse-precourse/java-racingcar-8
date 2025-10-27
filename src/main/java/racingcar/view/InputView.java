package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputView {
    public List<String> readCarNames() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = scanner.nextLine();

        return parseCarNames(line);
    }

    private List<String> parseCarNames(String line) {
        List<String> names = new ArrayList<>();
        for (String name : line.split(",")) {
            names.add(name.trim());
        }
        return names;
    }
}

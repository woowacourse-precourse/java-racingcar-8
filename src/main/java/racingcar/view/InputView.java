package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;

public class InputView {
    public List<String> readCarNames() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = scanner.nextLine();

        List<String> names = parseCarNames(line);
        validateCarNames(names);
        validateDuplicateNames(names);

        return names;
    }

    private List<String> parseCarNames(String line) {
        List<String> names = new ArrayList<>();
        for (String name : line.split(",")) {
            names.add(name.trim());
        }
        return names;
    }

    private void validateCarNames(List<String> names) {
        for (String name : names) {
            if (name.isEmpty() || name.length() < 1 || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다: " + name);
            }
        }
    }

    private void validateDuplicateNames(List<String> names) {
        Set<String> set = new HashSet<>();
        for (String n : names) {
            if (!set.add(n)) {
                throw new IllegalArgumentException("자동차 이름이 중복됩니다: " + n);
            }
        }
    }
}

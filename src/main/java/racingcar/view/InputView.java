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

    public int readTryCount() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = scanner.nextLine();

        return parsePositiveInteger(input);
    }

    private int parsePositiveInteger(String input) {
        try {
            int value = Integer.parseInt(input.trim());
            if (value <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력해야 합니다.");
        }
    }

    private List<String> parseCarNames(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 필요합니다.");
        }

        List<String> names = new ArrayList<>();
        for (String name : line.split(",")) {
            names.add(name.trim());
        }
        return names;
    }

    private void validateCarNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 필요합니다.");
        }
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

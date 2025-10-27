package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    public List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        List<String> names = splitByComma(line);
        validateNames(names);
        return names;
    }

    public int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        int count = parsePositiveInt(line);
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return count;
    }

    private List<String> splitByComma(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }
        String[] tokens = input.split(",");
        List<String> result = new ArrayList<>();
        for (String token : tokens) {
            result.add(token.trim());
        }
        return result;
    }

    private void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 하나 이상 입력해야 합니다.");
        }
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + n);
            }
        }
    }

    private int parsePositiveInt(String countStr) {
        try {
            return Integer.parseInt(countStr.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }
}

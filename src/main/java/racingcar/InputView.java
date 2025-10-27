package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        return parseNames(line);
    }

    public int readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        return parsePositiveInt(line);
    }

    private List<String> parseNames(final String line) {
        if (line == null) {
            throw new IllegalArgumentException("입력값이 null 입니다.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }

        String[] tokens = trimmed.split(",");
        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            String name = token.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름 항목이 포함되어 있습니다.");
            }
            names.add(name);
        }
        return names;
    }

    private int parsePositiveInt(final String line) {
        if (line == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 null 입니다.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }
        for (int i = 0; i < trimmed.length(); i++) {
            char ch = trimmed.charAt(i);
            if (ch < '0' || ch > '9') {
                throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
            }
        }
        int value = Integer.parseInt(trimmed);
        if (value < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return value;
    }
}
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
        validateNotNull(line, "입력값이 null 입니다.");
        validateNotEmpty(line.trim(), "자동차 이름은 비어 있을 수 없습니다.");
        return splitNames(line);
    }

    private List<String> splitNames(final String line) {
        String[] tokens = line.trim().split(",");
        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            addValidName(names, token.trim());
        }
        return names;
    }

    private void addValidName(final List<String> names, final String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("빈 이름 항목이 포함되어 있습니다.");
        }
        names.add(name);
    }

    private int parsePositiveInt(final String line) {
        validateNotNull(line, "시도 횟수 입력이 null 입니다.");
        String trimmed = line.trim();
        validateNotEmpty(trimmed, "시도 횟수는 비어 있을 수 없습니다.");
        validateIsNumber(trimmed);
        int value = Integer.parseInt(trimmed);
        validatePositive(value);
        return value;
    }

    private void validateIsNumber(final String text) {
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < '0' || ch > '9') {
                throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
            }
        }
    }

    private void validatePositive(final int value) {
        if (value < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    private void validateNotNull(final String text, final String message) {
        if (text == null) {
            throw new IllegalArgumentException(message);
        }
    }

    private void validateNotEmpty(final String text, final String message) {
        if (text.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
}

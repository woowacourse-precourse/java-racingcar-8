package racingcar.controller;

import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

import java.util.ArrayList;
import java.util.List;

public class RacingController {

    private final ConsoleInput input;
    private final ConsoleOutput output;

    public RacingController(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        output.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = input.readLine(); // 예) "pobi,woni,jun"

        List<String> carNames = splitByCommaAndTrim(rawNames);

        output.println("입력된 자동차 이름 개수: " + carNames.size());
        for (int i = 0; i < carNames.size(); i++) {
            output.println(" - 이름[" + i + "] = '" + carNames.get(i) + "'");
        }

        output.println("시도할 횟수는 몇 회인가요?");
        String rawTryCount = input.readLine(); // 예) "5"

        int tryCount = toIntStrict(rawTryCount);

        output.println("입력된 시도 횟수: " + tryCount);

    }

    private List<String> splitByCommaAndTrim(String raw) {
        List<String> result = new ArrayList<>();

        if (raw == null) {
            return result;
        }

        String[] parts = raw.split(",");
        for (int i = 0; i < parts.length; i++) {
            String name = parts[i];
            if (name == null) {
                name = "";
            }

            String trimmed = name.trim();

            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }

            if (trimmed.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1~5자만 가능합니다.");
            }

            result.add(trimmed);
        }

        return result;
    }

    private int toIntStrict(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어있습니다.");
        }

        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어있습니다.");
        }

        int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 숫자여야 합니다.");
        }

        return value;
    }
}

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
        String rawNames = input.readLine();

        List<String> names = splitByCommaAndTrim(rawNames);

        output.println("입력된 자동차 이름 개수: " + names.size());
        for (int i = 0; i < names.size(); i++) {
            output.println(" - 이름[" + i + "] = '" + names.get(i) + "'");
        }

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
            result.add(trimmed);
        }
        return result;
    }
}

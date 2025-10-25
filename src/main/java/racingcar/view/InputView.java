package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public InputView() {
    }

    public List<String> getNames() {
        while (true) {
            try {
                String input = Console.readLine();
                return validateNames(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<String> validateNames(String rawInput) {
        List<String> names = Arrays.stream(rawInput.split(","))
                .map(String::trim)
                .toList();
        for (String name : names) {
            nameRule(name);
        }
        return names;
    }

    private void nameRule(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 이름은 공백일 수 없습니다. 다시 입력해주세요.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("[ERROR] 이름은 최대 다섯 글자까지만 가능합니다. 다시 입력해주세요.");
        }
    }

    public Integer getMoveNum() {
        while (true) {
            try {
                String input = Console.readLine();
                return validateMoveNum(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Integer validateMoveNum(String rawInput) {
        try {
            int num = Integer.parseInt(rawInput);
            if (num < 0) {
                throw new IllegalArgumentException("[ERROR] 자동차가 이동할 횟수는 양의 정수여야 합니다. 다시 입력해주세요.");
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 자동차가 이동할 횟수는 양의 정수여야 합니다. 다시 입력해주세요.");
        }
    }
}

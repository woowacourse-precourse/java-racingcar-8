package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public InputView() {
    }

    public List<String> getNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return validateNames(input);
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
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return validateMoveNum(input);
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

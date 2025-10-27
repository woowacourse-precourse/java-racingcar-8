package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void validateName(String name) {
        if (name.length() < 1 || name.length() > 5) {
            throw new IllegalArgumentException("이름은 1자 이상, 5자 이하여야 합니다.");
        }
    }

    public static List<String> validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = input.split(",");
        List<String> carNames = new ArrayList<>();

        for (String name : names) {
            validateName(name);
            carNames.add(name);
        }

        return carNames;
    }

    public static int validateCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("이동 횟수를 입력해주세요.");
        }

        try {
            int count = Integer.parseInt(input.trim());

            if (count < 0) {
                throw new IllegalArgumentException("이동 횟수는 음수일 수 없습니다.");
            }

            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("이동 횟수는 숫자여야 합니다.");
        }
    }

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();
        List<String> carNames = validateCarNames(carNamesInput);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String countInput = Console.readLine();
        int count = validateCount(countInput);
    }



}

package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String[] inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String[] names = input.split(",");

        for (String name : names) {
            name = name.trim();
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1~5자 사이여야 합니다.");
            }
        }

        return names;
    }

    public int inputAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        try {
            int count = Integer.parseInt(Console.readLine());
            if (count <= 0) throw new IllegalArgumentException("횟수는 1 이상이어야 합니다.");
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력해주세요.");
        }
    }
}


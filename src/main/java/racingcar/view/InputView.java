package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static String[] readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        if (!input.contains(",")) {
            throw new IllegalArgumentException("자동차는 최소 2대 이상이어야 합니다.");
        }
        return input.split(",");
    }

    public static int readRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}

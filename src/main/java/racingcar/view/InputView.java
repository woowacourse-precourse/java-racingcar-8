package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String ASK_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ASK_TRY_COUNT = "시도할 횟수는 몇 회인가요?";

    public static String readCarNames() {
        System.out.println(ASK_NAMES);
        return Console.readLine();
    }

    public static int readTryCount() {
        System.out.println(ASK_TRY_COUNT);
        String line = Console.readLine();
        String s = line == null ? "" : line.trim();

        // 숫자만 허용
        if (s.isEmpty() || !s.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
        }
        int value = Integer.parseInt(s);
        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return value;
    }
}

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
        // 다음 스탭에서 숫자 검증을 정교화함
        return Integer.parseInt(line.trim());
    }
}

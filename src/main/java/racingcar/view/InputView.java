package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static String[] readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameString = Console.readLine();
        String[] names = nameString.split(",");

        return names;
    }

    public static int readTryCount() {
        int times = 0;
        System.out.println("시도할 횟수는 몇 회인가요?");
        try {
            times = Integer.parseInt(Console.readLine());
            System.out.println();

            if (times < 0) {
                throw new IllegalArgumentException("[ERROR] 이동 횟수는 0 이상이어야 합니다.");
            }

            return times;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 이동 횟수는 숫자만 입력 가능합니다.");
        }
    }
}

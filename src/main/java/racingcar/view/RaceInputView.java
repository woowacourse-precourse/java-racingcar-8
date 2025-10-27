package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class RaceInputView {

    public static void printCarInputMessage() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static String getCars() {
        return Console.readLine();
    }

    public static void printCountInputMessage() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static String getCount() {
        return Console.readLine();
    }
}

package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputReader {

    public int getTryNumber() {
        return Integer.parseInt(Console.readLine()); // TODO 문자열 -> 숫자 예외 처리
    }

    public String getCarNames() {
        return Console.readLine().trim();
    }

}

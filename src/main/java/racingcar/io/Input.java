package racingcar.io;

import camp.nextstep.edu.missionutils.Console;

/**
 * 사용자 입력을 처리하는 클래스.
 */
public class Input {
    /**
     * 사용자로부터 입력을 받아 반환한다.
     *
     * @return 입력받은 문자열 (공백 제거)
     */
    public static String getInput() {
        return Console.readLine().trim();
    }
}

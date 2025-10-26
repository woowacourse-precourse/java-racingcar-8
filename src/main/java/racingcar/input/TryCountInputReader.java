package racingcar.input;

import camp.nextstep.edu.missionutils.Console;

public class TryCountInputReader {

    public String read() {
        System.out.println("시도할 횟수는 몇 회인가요?");

        return Console.readLine();
    }
}

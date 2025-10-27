package racingcar.input;

import camp.nextstep.edu.missionutils.Console;

public class AttemptCountInputHandler {

    public int readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return parseAttemptCount(input);
    }

    public int parseAttemptCount(String input) {
        // trim()으로 앞뒤 공백을 제거하고 정수로 변환
        return Integer.parseInt(input.trim());
    }

}

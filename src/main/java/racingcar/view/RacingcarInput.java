package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

// 사용자 입력을 받아오는 역할의 클래스
public class RacingcarInput {

    // 경주할 자동차 이름을 쉼표로 구분해 입력
    public static List<String> inputRacingcarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }

    // 시도할 횟수를 숫자로 입력
    public static int inputRacingRound() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int input = Integer.parseInt(Console.readLine());
        return input;
    }
}

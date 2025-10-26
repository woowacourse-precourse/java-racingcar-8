package racingcar;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Input {
    public static List<String> getCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String inputText = Console.readLine();
        List<String> names = Arrays.asList(inputText.split(","));

        for (int i = 0; i < names.size(); i++) {
            names.set(i, names.get(i).trim());
        }

        return names;
    }

    public static int getAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int num = Integer.parseInt(Console.readLine());

        return num;
    }
}

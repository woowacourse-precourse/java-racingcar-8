package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashMap;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        Map<String, Integer> carMap = new HashMap<>();
        String[] names = inputNames.split(",");
        for (String name : names) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상에서 5자 이하만 가능합니다.");
            }
            carMap.put(name, 0);
        }

        System.out.println("시도할 회수는 몇회인가요?");
        String inputTry = Console.readLine();
        int tryCount = 0;
        try {
            tryCount = Integer.parseInt(inputTry);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력하세요.");
        }
    }
}

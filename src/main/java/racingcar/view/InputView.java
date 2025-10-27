package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.*;

public class InputView {
    public static List<String> readNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        String[] tokens = line.split(",");
        List<String> names = new ArrayList<>();
        for (String t : tokens) {
            String name = t.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("이름이 비어있습니다.");
            }
            names.add(name);
        }
        return names;
    }

    public static int readTries() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        try {
            int n = Integer.parseInt(line.trim());
            if (n <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해야 합니다.");
        }
    }
}
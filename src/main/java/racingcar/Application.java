package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String inputNames = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputTry = Console.readLine();

        List<String> carNames = parseCarNames(inputNames);

        // TODO: 시도 횟수 검증, 게임 실행, 결과 출력
    }

    private static List<String> parseCarNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        String[] parts = input.split(",");
        List<String> names = new ArrayList<>();
        for (String p : parts) {
            String t = p.trim();
            if (t.isEmpty() || t.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다: " + t);
            }
            names.add(t);
        }
        return names;
    }
}

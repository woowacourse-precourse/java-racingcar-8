package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Application {
    public static void main(String[] args) {

        //자동차 이름 입력
        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();

        //자동차 이름 입력값 validation
        if (carNamesInput == null || carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }

        //이름 파싱 및 검증
        String[] rawCarNames = carNamesInput.trim().split(",");
        Map<String, Integer> carMap = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        for (String rawCarName : rawCarNames) {
            String carName = rawCarName.trim();
            if (carName.isEmpty()) {
                throw new IllegalArgumentException("carNamesInput.empty");
            }
            if (carName.length() > 5) {
                throw new IllegalArgumentException("carNamesInput.long");
            }
            if (!seen.add(carName)) {
                throw new IllegalArgumentException("carNamesInput.duplicate");
            }
            carMap.put(carName, 0);
        }

        //경기 횟수 입력
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptsInput = Console.readLine();

        //횟수 입력값 validation
        if (attemptsInput == null || attemptsInput.trim().isEmpty()) {
            throw new IllegalArgumentException("attemptsInput.empty");
        } else if (!attemptsInput.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("attemptsInput.number");
        }

        int attempts = Integer.parseInt(attemptsInput);
        if (attempts < 0) {
            throw new IllegalArgumentException("attemptsInput.lt.0");
        } else if (attempts == 0) {
            System.out.println("\n시도 횟수가 0회입니다. 경주를 실행하지 않습니다.\n");
        }
    }
}

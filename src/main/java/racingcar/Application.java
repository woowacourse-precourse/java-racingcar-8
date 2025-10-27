package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        try {
            // 자동차 이름 입력
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            String[] names = Console.readLine().split(",");
            List<String> carNames = new ArrayList<>();
            for (String name : names) {
                name = name.trim();
                if (name.isEmpty() || name.length() > 5) {
                    throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
                }
                carNames.add(name);
            }

            // 시도 횟수 입력
            System.out.println("시도할 회수는 몇회인가요?");
            int tryCount = Integer.parseInt(Console.readLine());
            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }

            // 각 자동차 위치 초기화
            Map<String, Integer> positions = new LinkedHashMap<>();
            for (String name : carNames) {
                positions.put(name, 0);
            }

            System.out.println("\n실행 결과");

            // 경주 진행
            for (int i = 0; i < tryCount; i++) {
                for (String name : carNames) {
                    int randomNumber = Randoms.pickNumberInRange(0, 9);
                    if (randomNumber >= 4) {
                        positions.put(name, positions.get(name) + 1);
                    }
                }

                // 결과 출력
                for (String name : carNames) {
                    System.out.println(name + " : " + "-".repeat(positions.get(name)));
                }
                System.out.println();
            }

            // 우승자 계산
            int maxPosition = positions.values().stream()
                    .max(Integer::compareTo)
                    .orElse(0);

            List<String> winners = positions.entrySet().stream()
                    .filter(e -> e.getValue() == maxPosition)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            System.out.println("최종 우승자 : " + String.join(",", winners));

        } catch (IllegalArgumentException e) {
            throw e; // 테스트 요구사항: 예외 발생 후 종료
        }
    }
}

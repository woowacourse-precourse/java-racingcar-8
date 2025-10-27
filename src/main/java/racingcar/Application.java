package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Map<String, Integer> cars = createCars(Console.readLine());

        System.out.println("시도할 횟수는 몇 회인가요?");
        int rounds = parseRounds(Console.readLine());

        System.out.println("\n실행 결과");
        for (int i = 0; i < rounds; i++) {
            runRound(cars);
        }

        System.out.println("최종 우승자 : " + String.join(", ", findWinners(cars)));
    }

    private static Map<String, Integer> createCars(String input) {
        Map<String, Integer> cars = new LinkedHashMap<>();
        for (String name : input.split(",")) {
            String trimmed = name.trim();
            if (trimmed.length() > 5 || trimmed.isEmpty()) {
                throw new IllegalArgumentException();
            }
            cars.put(trimmed, 0);
        }
        return cars;
    }

    private static int parseRounds(String input) {
        int rounds = Integer.parseInt(input);
        if (rounds <= 0) {
            throw new IllegalArgumentException();
        }
        return rounds;
    }

    private static void runRound(Map<String, Integer> cars) {
        // 각 자동차 전진 처리
        for (String carName : cars.keySet()) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                cars.put(carName, cars.get(carName) + 1);
            }
        }

        // 각 라운드 결과 출력
        for (String carName : cars.keySet()) {
            int position = cars.get(carName);
            System.out.println(carName + " : " + "-".repeat(position));
        }
        System.out.println();
    }

    private static List<String> findWinners(Map<String, Integer> cars) {
        // 최대값 찾기
        int maxPosition = Collections.max(cars.values());

        // 우승자들 찾기
        List<String> winners = new ArrayList<>();
        for (String carName : cars.keySet()) {
            if (cars.get(carName) == maxPosition) {
                winners.add(carName);
            }
        }

        return winners;
    }
}

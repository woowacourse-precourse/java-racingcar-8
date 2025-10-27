package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Map<String, Integer> cars = createCars(Console.readLine());

        System.out.println("시도할 횟수는 몇 회인가요?");
        int rounds = parseRounds(Console.readLine());

        System.out.println("\n실행 결과");
    }

    private static Map<String, Integer> createCars(String input) {
        Map<String, Integer> cars = new LinkedHashMap<>();
        for (String name : input.split(",")) {
            String trimmed = name.trim();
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
}

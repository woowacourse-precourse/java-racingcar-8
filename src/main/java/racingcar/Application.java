package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.stream.Collectors;


public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = Console.readLine();
        List<String> names = InputValidator.parseNames(rawNames);
        InputValidator.validateNames(names);
        Map<String, Integer> cars = new LinkedHashMap<>();
        for (String n : names) cars.put(n, 0);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawRounds = Console.readLine();
        int rounds = InputValidator.validateRounds(rawRounds);
        System.out.println();

        System.out.println("실행 결과");
        runRace(cars, rounds);

        printWinners(cars);
    }


    static void runRace(Map<String, Integer> cars, int rounds){
        for (int i=0; i<rounds; i++) {
            moveCars(cars);
            printRound(cars);
            System.out.println();
        }
    }


    static void moveCars(Map<String, Integer> cars){
        for (Map.Entry<String, Integer> car : cars.entrySet()) {
            int pick = Randoms.pickNumberInRange(RaceRules.RAND_MIN, RaceRules.RAND_MAX);
            if (pick>=RaceRules.MOVE_THRESHOLD) {
                car.setValue(car.getValue()+1);
            }
        }
    }
    static void printRound(Map<String, Integer> cars){
        for (Map.Entry<String, Integer> car : cars.entrySet()) {
            System.out.println(car.getKey() + " : " + "-".repeat(car.getValue()));
        }
    }

    static void printWinners(Map<String, Integer> cars){
        int max = cars.values().stream().max(Integer::compareTo).orElse(0);

        String winners = cars.entrySet().stream()
                .filter(e -> e.getValue() == max)
                .map(Map.Entry::getKey)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + winners);
    }
}

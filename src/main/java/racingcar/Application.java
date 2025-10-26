package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = Console.readLine();
        List<String> names = parseNames(rawNames);
        validateNames(names);
        Map<String, Integer> cars = names.stream()
                .collect(Collectors.toMap(n -> n, n -> 0, (a, b) -> a, LinkedHashMap::new));

        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawRounds = Console.readLine();
        int rounds = validateRounds(rawRounds);
        System.out.println();

        System.out.println("실행 결과");
        runRace(cars, rounds);

        printWinners(cars);
    }

    static List<String> parseNames(String line) {
        if (line == null) line = "";
        return Arrays.stream(line.split(",", -1))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    static void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차가 최소 1개 이상이어야 합니다.");
        }
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1-5자여야 합니다: " + name);
            }
        }
        Set<String> set = new HashSet<>(names);
        if (set.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    static int validateRounds(String num){
        if (num == null || num.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }
        final String s = num.trim();
        final int n;
        try{
            n = Integer.parseInt(s);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 정수 형태여야 합니다.");
        }
        if (n < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
        return n;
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

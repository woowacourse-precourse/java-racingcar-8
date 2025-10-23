package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        List<String> names = parseNames(line);
        validateNames(names);
        Map<String, Integer> cars = names.stream().collect(Collectors.toMap(n -> n, n -> 0, (a, b) -> a, LinkedHashMap::new));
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
}

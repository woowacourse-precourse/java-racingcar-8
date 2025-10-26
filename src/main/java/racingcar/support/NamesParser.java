package racingcar.support;

import racingcar.domain.Car;

import java.util.*;

public final class NamesParser {
    private NamesParser() { }

    public static List<Car> parse(String raw) {
        String s = normalize(raw);
        List<String> names = splitAndValidate(s);
        ensureNoDuplicates(names);
        return toCars(names);
    }

    private static String normalize(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("이름 입력이 비어있습니다.");
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("자동차는 한 대 이상이어야 합니다.");
        }
        return trimmed;
    }

    private static List<String> splitAndValidate(String s) {
        String[] tokens = s.split(",", -1);
        List<String> names = new ArrayList<>(tokens.length);
        for (String token : tokens) {
            String name = token.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            }
            names.add(name);
        }
        return names;
    }

    private static void ensureNoDuplicates(List<String> names) {
        Set<String> seen = new HashSet<>();
        for (String n : names) {
            if (!seen.add(n)) {
                throw new IllegalArgumentException("중복된 이름이 있습니다: " + n);
            }
        }
    }

    private static List<Car> toCars(List<String> names) {
        List<Car> cars = new ArrayList<>(names.size());
        for (String n : names) {
            cars.add(new Car(n));
        }
        return cars;
    }
}

package racingcar.adapter.input;

import java.util.*;
import racingcar.domain.CarName;

public final class InputParser {
    private InputParser() {}

    public static List<CarName> parseNames(String line) {
        if (line == null) throw new IllegalArgumentException();
        String trimmed = line.trim();
        if (trimmed.isEmpty()) throw new IllegalArgumentException();

        String[] tokens = trimmed.split("\\s*,\\s*", -1);
        List<CarName> result = new ArrayList<>(tokens.length);
        Set<String> dup = new HashSet<>();

        for (String t : tokens) {
            String name = t.trim();
            if (name.isEmpty()) throw new IllegalArgumentException();
            if (name.length() > 5) throw new IllegalArgumentException();
            if (!dup.add(name)) throw new IllegalArgumentException();
            result.add(new CarName(name));
        }
        return result;
    }

    public static int parseRounds(String line) {
        if (line == null) throw new IllegalArgumentException();
        String s = line.trim();
        if (!s.matches("^[1-9][0-9]*$")) throw new IllegalArgumentException();
        return Integer.parseInt(s);
    }
}
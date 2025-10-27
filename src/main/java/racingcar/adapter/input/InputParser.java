package racingcar.adapter.input;

import racingcar.domain.CarName;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class InputParser {
    public static List<CarName> parseNames(String line) {
        String[] tokens = line.trim().split("\\s*,\\s*", -1);
        if (tokens.length == 0) throw new IllegalArgumentException();
        Set<String> dup = new HashSet<>();
        List<CarName> names = new ArrayList<>();
        for (String t : tokens) {
            String n = t.trim();
            if (n.isEmpty() || n.length() > 5) throw new IllegalArgumentException();
            if (!dup.add(n)) throw new IllegalArgumentException();
            names.add(new CarName(n));
        }
        return names;
    }
    public static int parseRounds(String line) {
        String s = line.trim();
        if (!s.matches("^[1-9][0-9]*$")) throw new IllegalArgumentException();
        return Integer.parseInt(s);
    }
}

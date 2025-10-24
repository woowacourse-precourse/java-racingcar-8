package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class InputNamesSplitter {

    public static List<String> getSplitNames(String input) {
        List<String> names = new ArrayList<>();

        String[] split = input.split(",");
        for (String s : split) {
            names.add(s.trim());
        }
        return names;
    }
}

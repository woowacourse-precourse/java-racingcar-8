package racingcar;

import java.util.ArrayList;
import java.util.List;

public class InputNamesSplitter {

    public List<String> getSplitNames(String input) {
        List<String> names = new ArrayList<>();

        String[] split = input.split(",");
        for (String s : split) {
            names.add(s.trim());
        }
        return names;
    }
}

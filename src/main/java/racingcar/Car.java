package racingcar;

import java.util.Arrays;
import java.util.List;

public class Car {
    public static List<String> NameSplitter(String inputText) {
        List<String> names = Arrays.asList(inputText.split(","));

        for (int i = 0; i < names.size(); i++) {
            names.set(i, names.get(i).trim());
        }

        return names;
    }
}

package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class StringParser {

    private StringParser() {
    }

    public static List<String> parseCarNames(String input) {

        List<String> nameList = new ArrayList<>();
        String[] nameCollection = input.split(",");

        for (String name : nameCollection) {
            String trimName = name.trim();
            nameList.add(trimName);
        }
        return nameList;
    }
}

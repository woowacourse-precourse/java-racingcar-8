package racingcar;

import java.util.Arrays;
import java.util.List;

public class Car {
    public static List<String> NameSplitter(String inputText) {
        List<String> names = Arrays.asList(inputText.split(","));

        for (int i = 0; i < names.size(); i++) {
            names.set(i, names.get(i).trim());

            if (names.get(i).length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }


        return names;
    }
}

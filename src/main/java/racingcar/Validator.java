package racingcar;

import java.util.List;

public class Validator {

    public static void lengthMoreThanFive(List<String> stringList) {
        for(String str : stringList) {
            if(str.length() > 5) throw new IllegalArgumentException();
        }
    }
}

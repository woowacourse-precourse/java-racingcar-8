package racingcar.parser;

import java.util.ArrayList;
import java.util.List;
import racingcar.validate.NameValidate;

public class NameParser {

    private static final String DELIMITER = ",";

    public static List<String> parse(String input) {
        NameValidate.validateEmptySpace(input);

        List<String> names = new ArrayList<>();

        String[] temp = input.split(DELIMITER, -1);

        for (String name : temp) {
            NameValidate.validateEmptySpace(name);
            NameValidate.validateCharacters(input);
            names.add(NameValidate.name(name));
        }

        NameValidate.uniqueCheck(names);

        return names;
    }
}

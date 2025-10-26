package racingcar.domain.name;

import racingcar.domain.input.Input;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NameParser {
    private static final String DELIMITER = ",";
    
    public static Names parse(Input input) {
        List<Name> nameList = Arrays.stream(input.getValue().split(DELIMITER))
                .map(String::strip)
                .map(Name::new)
                .collect(Collectors.toList());
        
        return new Names(nameList);
    }
    
    private NameParser() {
    }
}
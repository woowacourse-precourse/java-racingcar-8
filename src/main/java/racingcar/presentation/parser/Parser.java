package racingcar.presentation.parser;

import java.util.List;

public interface Parser {
    List<String> parseCarNames(String input);

    int parseInt(String input);
}

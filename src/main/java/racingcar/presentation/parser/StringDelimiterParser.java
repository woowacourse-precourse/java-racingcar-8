package racingcar.presentation.parser;

import java.util.List;

public class StringDelimiterParser implements Parser {
    @Override
    public List<String> parseCarNames(String input) {
        input = input.trim();
        List<String> split = List.of(input.split(","));
        return split;
    }

    @Override
    public int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력해야 합니다.");
        }
    }
}

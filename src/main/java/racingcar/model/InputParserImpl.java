package racingcar.model;

import java.util.Arrays;
import java.util.List;

public class InputParserImpl implements InputParser {
    private final DelimiterProvider delimiterProvider;

    public InputParserImpl(
            DelimiterProvider delimiterProvider
    ) {
        this.delimiterProvider = delimiterProvider;
    }

    @Override
    public List<String> parseCarNames(String rawInput) {
        Delimiter delimiter = delimiterProvider.nameDelimiter();

        String[] splitInput = rawInput.split(delimiter.getValue());

        return Arrays.stream(splitInput)
                .toList();
    }
}

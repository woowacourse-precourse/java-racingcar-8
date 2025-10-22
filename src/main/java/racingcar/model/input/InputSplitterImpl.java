package racingcar.model.input;

import java.util.Arrays;
import java.util.List;

public class InputSplitterImpl implements InputSplitter {
    private final DelimiterProvider delimiterProvider;

    public InputSplitterImpl(
            DelimiterProvider delimiterProvider
    ) {
        this.delimiterProvider = delimiterProvider;
    }

    @Override
    public List<String> splitCarNames(String rawInput) {
        Delimiter delimiter = delimiterProvider.nameDelimiter();

        String[] splitInput = rawInput.split(delimiter.getValue());

        return Arrays.stream(splitInput)
                .toList();
    }
}

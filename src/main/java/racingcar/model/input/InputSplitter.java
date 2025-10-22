package racingcar.model.input;

import java.util.List;

public interface InputSplitter {
    List<String> splitCarNames(String rawInput);
}

package racingcar.model;

import java.util.List;

public interface InputSplitter {
    List<String> splitCarNames(String rawInput);
}

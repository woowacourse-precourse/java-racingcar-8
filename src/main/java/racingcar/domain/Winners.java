package racingcar.domain;

import java.util.List;
import java.util.StringJoiner;

public final class Winners {
    public final List<String> names;

    public Winners(List<String> names) {
        this.names = List.copyOf(names);
    }

    public List<String> names() {
        return names;
    }

    public String joinByComma() {
        return String.join(", ", names);
    }
}

package racingcar.snapshot;

import java.util.List;

public record WinnerList(List<String> names) {
    public String format() {
        if (names.size() == 1) {
            return names.getFirst();
        }
        return String.join(",", names);
    }
}

package racingcar.ui.input;

import java.util.Arrays;
import java.util.List;

public class NamesParser {
    public static List<String> parseCommaSeparated(String raw) {
        if (raw == null) return List.of(); // 파싱 단계에서만 null 방어
        return Arrays.stream(raw.split(","))
                .map(String::trim)           // 트림만
                .toList();
    }
}

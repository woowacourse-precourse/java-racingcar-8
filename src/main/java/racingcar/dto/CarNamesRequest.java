package racingcar.dto;

import java.util.List;
import java.util.regex.Pattern;
import org.junit.platform.commons.util.StringUtils;

public record CarNamesRequest(
        List<String> carNames
) {
    private static final String DELIMITER = ",";

    public static CarNamesRequest of(final String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }

        final List<String> names =  Pattern.compile(DELIMITER)
                .splitAsStream(input)
                .map(String::trim)
                .toList();

        return new CarNamesRequest(names);
    }
}

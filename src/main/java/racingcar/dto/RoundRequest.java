package racingcar.dto;

import org.junit.platform.commons.util.StringUtils;

public record RoundRequest(
        int round
) {
    public static RoundRequest of(final String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }
        try {
            final int round = Integer.parseInt(input);
            return new RoundRequest(round);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해주세요.");
        }
    }
}

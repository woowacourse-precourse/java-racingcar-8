package racingcar.controller.command;

import org.junit.platform.commons.util.StringUtils;
import racingcar.exception.ErrorMessage;

public class Input {

    private static final int MIN_TRY_ROUND = 1;
    private final String rawCarName;
    private final String rawTryRound;

    public Input(String rawCarName, String rawTryRound) {
        validate(rawCarName, rawTryRound);
        this.rawCarName = rawCarName;
        this.rawTryRound = rawTryRound;
    }

    public String getRawCarName() {
        return rawCarName;
    }

    public int getRawTryRound() {
        return Integer.parseInt(rawTryRound);
    }

    private void validate(String rawCarName, String rawTryRound) {
        if (StringUtils.isBlank(rawCarName) || StringUtils.isBlank(rawTryRound)) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }

        try {
            if (Integer.parseInt(rawTryRound) < MIN_TRY_ROUND) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_COUNT_RANGE.getMessage(rawTryRound));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_COUNT_FORMAT.getMessage(rawTryRound));
        }
    }
}

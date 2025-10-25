package racingcar.controller.command;

import org.junit.platform.commons.util.StringUtils;
import racingcar.exception.ErrorMessage;

public class Input {

    private static final int MIN_TRY_ROUND = 1;
    private final String carName;
    private final String tryRound;

    public Input(String carName, String tryRound) {
        validate(carName, tryRound);
        this.carName = carName;
        this.tryRound = tryRound;
    }

    public String getCarName() {
        return carName;
    }

    public int getTryRound() {
        return Integer.parseInt(tryRound);
    }

    private void validate(String carName, String tryRound) {
        if (StringUtils.isBlank(carName) || StringUtils.isBlank(tryRound)) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }

        try {
            int count = Integer.parseInt(tryRound);
            if (count < MIN_TRY_ROUND) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_COUNT_RANGE.getMessage(tryRound));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_COUNT_FORMAT.getMessage(tryRound));
        }
    }
}

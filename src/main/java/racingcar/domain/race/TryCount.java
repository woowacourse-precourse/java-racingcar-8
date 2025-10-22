package racingcar.domain.race;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class TryCount {
    private final int count;

    private TryCount(int count) {
        naturalNumberValidate(count);
        this.count = count;
    }
    public static TryCount of(String data) {
        try {
            int parseInt = Integer.parseInt(data);
            return new TryCount(parseInt);
        }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
        }
    }

    public void repeat(Runnable task) {
        for (int i = 0; i < count; i++) {
            task.run();
        }
    }

    private void naturalNumberValidate(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
        }
    }
}

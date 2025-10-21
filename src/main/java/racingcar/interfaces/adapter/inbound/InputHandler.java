package racingcar.interfaces.adapter.inbound;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class InputHandler {
    public static int parseInt(String data) {
        try {
            int parseInt = Integer.parseInt(data);
            if (parseInt <= 0) {
                throw new IllegalArgumentException(ErrorMessages.CAR_COUNT_INTEGER_ERROR.formatObject());
            }
            return parseInt;
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.CAR_COUNT_INTEGER_ERROR.formatObject());
        }
    }
}

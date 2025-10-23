package racingcar.interfaces.adapter.inbound.parse;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class TryCountParser implements Parser<Integer> {
    @Override
    public Integer parse(String data) {
        try {
            return Integer.parseInt(data);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
        }
    }
}

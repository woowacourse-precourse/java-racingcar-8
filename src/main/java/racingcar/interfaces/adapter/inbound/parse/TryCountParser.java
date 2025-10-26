package racingcar.interfaces.adapter.inbound.parse;

import racingcar.domain.race.TryCount;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class TryCountParser implements Parser<TryCount> {
    @Override
    public TryCount parse(String data) {
        try {
            return new TryCount(Integer.parseInt(data));

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
        }
    }
}

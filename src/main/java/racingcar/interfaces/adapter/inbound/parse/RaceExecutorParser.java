package racingcar.interfaces.adapter.inbound.parse;

import racingcar.domain.race.RaceExecutor;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class RaceExecutorParser implements Parser<RaceExecutor> {
    @Override
    public RaceExecutor parse(String data) {
        try {
            return new RaceExecutor(Integer.parseInt(data));

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.TRY_COUNT_INTEGER_ERROR.formatObject());
        }
    }
}

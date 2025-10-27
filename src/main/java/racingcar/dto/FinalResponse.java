package racingcar.dto;

import java.util.List;
import racingcar.view.Message;

public record FinalResponse(List<String> winners ) {
    private static final String DELIMITER = ",";

    public String getResponse() {
        String divideNames = String.join(DELIMITER, winners);
        return String.format(Message.RESPONSE_WINNER.getMessage(),divideNames);
    }


}

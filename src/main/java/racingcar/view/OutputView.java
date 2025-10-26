package racingcar.view;

import java.util.List;
import racingcar.domain.RoundResult;

public interface OutputView {

    void printStartMessage();

    void printRoundResult(RoundResult result);

    void printWinners(List<String> winners);
}

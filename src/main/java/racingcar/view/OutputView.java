package racingcar.view;

import java.util.List;

public interface OutputView {
    void printExecutionHeader();
    void printRound(List<String> roundSnapshots);
    void printWinners(String winnersJoined);
}

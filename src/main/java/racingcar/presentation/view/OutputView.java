package racingcar.presentation.view;

import java.util.List;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;

public interface OutputView {
    void printInputCarNamesGuidance();

    void printInputRoundCountGuidance();

    void printRoundResults(List<RoundHistory> roundHistories);

    void printWinner(List<RacingCarSnapshot> winners);


}

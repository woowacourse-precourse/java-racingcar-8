package racingcar.presentation.view;

import java.util.List;
import racingcar.domain.RacingCarSnapshot;

public interface OutputView {
    void printInputCarNamesGuidance();

    void printInputRoundCountGuidance();

    void printRoundResults(List<List<RacingCarSnapshot>> roundHistories);

    void printWinner(List<RacingCarSnapshot> winners);


}

package racingcar.view;

import java.util.List;
import racingcar.domain.RacingCars;

public interface OutputView {

    void printStartMessage();

    void printRoundResult(RacingCars racingCars);

    void printWinners(List<String> winners);
}

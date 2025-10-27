package racingcar.view;

import java.util.List;
import racingcar.dto.CarDto;

public interface OutputView {
    void printCarNameGuide();

    void printForwardCountGuide();

    void printRaceProgressHeader();

    void printRaceProgress(List<CarDto> cars);

    void printRaceResult(List<String> winnerNames);

    void printEmptyLine();
}

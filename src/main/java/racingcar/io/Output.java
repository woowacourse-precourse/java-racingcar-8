package racingcar.io;

import java.util.List;
import racingcar.domain.Car;

public interface Output {
    void showStart();

    void showRound(List<Car> entries);

    void showWinners(List<Car> winners);

    void showError(String message);
}
package racingcar.common.observer;

import java.util.List;
import racingcar.domain.Car;

public interface RacingObserver {

    void onGameStart();

    void onRoundEnd(List<Car> roundResult);

    void onGameEnd(List<String> winners);
}
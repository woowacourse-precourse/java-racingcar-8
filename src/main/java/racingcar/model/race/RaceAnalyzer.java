package racingcar.model.race;

import java.util.List;
import racingcar.model.car.Cars;

public interface RaceAnalyzer {
    List<String> getWinnerNames(Cars cars);
}

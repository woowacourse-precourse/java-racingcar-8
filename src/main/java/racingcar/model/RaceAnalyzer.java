package racingcar.model;

import java.util.List;
import racingcar.dto.CarDto;

public interface RaceAnalyzer {
    List<String> getWinnerNames(Cars cars);
}

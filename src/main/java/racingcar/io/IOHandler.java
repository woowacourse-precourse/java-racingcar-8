package racingcar.io;


import racingcar.dto.RacingCars;
import racingcar.service.dto.RoundHistory;

public interface IOHandler {

    String getCarNames();
    int getTryCount();
    void renderRoundHistory(RoundHistory roundHistory);
    void renderWinners(RacingCars winners);
}

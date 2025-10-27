package racingcar.io;

import java.util.List;

public interface Writer {
    void askForCarNames();
    void askForTryCount();
    void printRaceResultHeader();
    void printRaceProgress(List<CarStatus> cars);
    void printRaceResult(List<String> winnerNames);
    void print(String message);
}

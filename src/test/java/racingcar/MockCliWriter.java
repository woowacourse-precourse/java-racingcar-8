package racingcar;

import racingcar.io.CarStatus;
import racingcar.io.CliWriter;
import racingcar.io.Writer;

import java.util.ArrayList;
import java.util.List;

public class MockCliWriter extends CliWriter implements Writer {
    int printRaceProgressCalledTimes = 0;
    boolean printRaceResultCalled = false;
    List<String> winnerNames = new ArrayList<>();

    public void clear() {
        printRaceProgressCalledTimes = 0;
        printRaceResultCalled = false;
        winnerNames.clear();
    }

    @Override
    public void askForCarNames() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void askForTryCount() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void printRaceResultHeader() {
        //noop
    }

    @Override
    public void printRaceProgress(List<CarStatus> cars) {
        printRaceProgressCalledTimes++;
    }

    @Override
    public void printRaceResult(List<String> winnerNames) {
        printRaceResultCalled = true;
        this.winnerNames = winnerNames;
    }

    @Override
    public void print(String message) {
        throw new UnsupportedOperationException();
    }
}

package racingcar.model;

import java.util.List;

public class Racing {
    private int nowTurn;
    private final int lastTurn;
    private List<Car> cars;

    public Racing(int lastTurn) {
        validateLastTurn(lastTurn);
        this.lastTurn = lastTurn;
    }

    private void validateLastTurn(int lastTurn) {
        if (lastTurn < 0) throw new IllegalArgumentException(ExceptionMessage.INVALID_LAST_TURN.getMessage());
    }

    public int getNowTurn() {
        return nowTurn;
    }

    public int getLastTurn() {
        return lastTurn;
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}

package racingcar.domain;

import java.util.List;

public class Race {
    private final Grid grid;
    private final NumberSource numberSource;

    public Race(Grid grid, NumberSource numberSource) {
        this.grid = grid;
        this.numberSource = numberSource;
    }

    public void advanceRound() {
        grid.moveAll(numberSource);
    }

    public List<Car> entries() {
        return grid.entries();
    }

    public List<Car> winners() {
        return grid.winners();
    }
}
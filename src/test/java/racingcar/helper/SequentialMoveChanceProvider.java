package racingcar.helper;

import java.util.ArrayList;
import java.util.List;
import racingcar.hexagon.domain.value.MovableState;
import racingcar.hexagon.outbound.Randomizer;

public class SequentialMoveChanceProvider implements Randomizer<MovableState> {
    private final List<MovableState> states;
    private int index = 0;

    private SequentialMoveChanceProvider(List<MovableState> states) {
        this.states = new ArrayList<>(states);
    }

    public static SequentialMoveChanceProvider provideOf(List<MovableState> states) {
        return new SequentialMoveChanceProvider(states);
    }

    @Override
    public MovableState get() {
        return states.get(index++);
    }
}

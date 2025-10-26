package racingcar.controller.dto;

import java.util.List;

public class RoundSnapshot {
    private List<CarState> states;

    public RoundSnapshot(List<CarState> states) {
        this.states = states;
    }

    public List<CarState> getStates() {
        return states;
    }
}

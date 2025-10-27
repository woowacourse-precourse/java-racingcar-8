package racingcar.app;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Racing;
import racingcar.phase.Phase;

public class RacingProcessor {

    private final List<Phase> phaseList;

    public RacingProcessor(List<Phase> phaseList) {
        this.phaseList = new ArrayList<>(phaseList);
    }

    public void process(Racing racing) {
        phaseList.forEach(phase -> phase.start(racing));
    }

}

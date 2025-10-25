package racingcar.infra;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.port.NumberPicker;

public class RaceNumberPicker implements NumberPicker {
    @Override
    public int nextRace() {
        return Randoms.pickNumberInRange(0, 9);
    }
}

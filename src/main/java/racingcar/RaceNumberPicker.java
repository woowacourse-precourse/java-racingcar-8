package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RaceNumberPicker implements NumberPicker {
    @Override
    public int nextRace() {
        return Randoms.pickNumberInRange(0, 9);
    }
}

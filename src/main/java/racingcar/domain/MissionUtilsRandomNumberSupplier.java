package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public final class MissionUtilsRandomNumberSupplier implements RandomNumberSupplier {

    @Override
    public int next0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
}

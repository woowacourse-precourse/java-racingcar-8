package racingcar.adaptor;

import static racingcar.hexagon.domain.value.MovableState.MOVE;
import static racingcar.hexagon.domain.value.MovableState.STOP;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.hexagon.domain.value.MovableState;
import racingcar.hexagon.outbound.Randomizer;

public class MoveChanceProvider implements Randomizer<MovableState> {

    @Override
    public MovableState get() {
        int number = Randoms.pickNumberInRange(0, 9);
        if(number > 4){
            return MOVE;
        }
        return STOP;
    }
}

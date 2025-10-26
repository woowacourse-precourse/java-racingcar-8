package racingcar.move;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public interface Move {
    int CAN_MOVE_MIN = 0;
    int CAN_MOVE_MAX = 9;

    default int randomNumToGo() {
        return pickNumberInRange(CAN_MOVE_MIN, CAN_MOVE_MAX);
    }

    int move();
}
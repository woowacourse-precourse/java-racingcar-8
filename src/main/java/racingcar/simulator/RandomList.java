package racingcar.simulator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class RandomList {
    public static List<Integer> getList(List<Integer> before) {
        List<Integer> update = new ArrayList<>();
        for (int move : before) {
            if (go()) {
                update.add(move + 1);
            } else {
                update.add(move);
            }
        }
        return update;
    }

    public static boolean go() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}

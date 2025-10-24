package racingcar.simulator;

import java.util.ArrayList;
import java.util.List;

public class Racing {
    public static List<Integer> race(int count, int cars) {
        List<Integer> moved = init(cars);
        for (int i = 0; i < count; i++) {
            List<Integer> update = RandomList.getList(moved);
            System.out.println(update);
            moved = update;
        }
        return moved;
    }

    private static List<Integer> init(int cars) {
        List<Integer> moved = new ArrayList<>();

        for (int i = 0; i < cars; i++) {
            moved.add(0);
        }

        return moved;
    }
}

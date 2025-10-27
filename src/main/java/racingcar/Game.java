package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final List<Car> cars;
    private final Move move;

    public Game(List<Car> cars, Move move) {
        this.cars = cars;
        this.move = move;
    }

    public void run(int attempts) {
        Output.printHeader();
        for (int i = 0; i < attempts; i++) {
            moveAll();
            Output.printRound(cars);
        }
        List<String> winners = findWinners();
        Output.printWinners(winners);
    }

    private void moveAll() {
        for (int i = 0; i < cars.size(); i++) {
            Car c = cars.get(i);
            c.moveIf(move);
        }
    }

    private int findMaxPosition() {
        int max = 0;
        for (int i = 0; i < cars.size(); i++) {
            int pos = cars.get(i).getPosition();
            if (pos > max) {
                max = pos;
            }
        }
        return max;
    }

    private List<String> findWinners() {
        int max = findMaxPosition();
        List<String> names = new ArrayList<String>();
        for (int i = 0; i < cars.size(); i++) {
            Car c = cars.get(i);
            if (c.getPosition() == max) {
                names.add(c.getName());
            }
        }
        return names;
    }
}


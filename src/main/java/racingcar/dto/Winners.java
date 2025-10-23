package racingcar.dto;

import java.util.List;
import racingcar.model.Car;

public class Winners {

    private final List<String> winners;

    public Winners(List<String> winners) {
        this.winners = List.copyOf(winners);
    }

    public String formatWinner() {
        return String.join(", ", winners);
    }
}

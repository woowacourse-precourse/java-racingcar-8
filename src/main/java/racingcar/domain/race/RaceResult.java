package racingcar.domain.race;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.domain.car.Car;

public class RaceResult {
    // 각 라운드의 스냅샷(얕은 스냅샷: 이름/위치 값만 보관)
    private final List<List<CarSnapshot>> rounds = new ArrayList<>();

    public void recordRound(List<Car> cars) {
        List<CarSnapshot> snapshot = new ArrayList<>();
        for (Car c : cars) {
            snapshot.add(new CarSnapshot(c.getName(), c.getPosition()));
        }
        rounds.add(Collections.unmodifiableList(snapshot));
    }

    public List<List<CarSnapshot>> rounds() {
        return Collections.unmodifiableList(rounds);
    }

    public List<CarSnapshot> finalSnapshot() {
        if (rounds.isEmpty()) return List.of();
        return rounds.getLast();
    }

    public record CarSnapshot(String name, int position) {
    }
}
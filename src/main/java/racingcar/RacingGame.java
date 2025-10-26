package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

final class RacingGame {
    private final Map<String, Integer> cars;

    RacingGame(Map<String, Integer> cars) {
        this.cars = new LinkedHashMap<>(cars);
    }

    void playRound() {
        for (Entry<String, Integer> e : cars.entrySet()) {
            int pick = Randoms.pickNumberInRange(RaceRules.RAND_MIN, RaceRules.RAND_MAX);
            if (pick >= RaceRules.MOVE_THRESHOLD) {
                e.setValue(e.getValue() + 1);
            }
        }
    }

    Map<String, Integer> getCars() {
        return Collections.unmodifiableMap(cars);
    }

    String winnerNames() {
        int max = cars.values().stream().max(Integer::compareTo).orElse(0);
        return cars.entrySet().stream()
                .filter(e -> e.getValue() == max)
                .map(Entry::getKey)
                .collect(Collectors.joining(", "));
    }
}
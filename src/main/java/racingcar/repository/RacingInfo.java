package racingcar.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RacingInfo {
    private static final RacingInfo instance = new RacingInfo();
    private Map<String, Integer> carsNameMap = new HashMap<>();
    private int times;

    private RacingInfo() {}

    public static RacingInfo getInstance() {
        return instance;
    }

    public void saveCarNames(List<String> carNames) {
        carsNameMap.clear();
        for (String name : carNames) {
            carsNameMap.put(name, 0);
        }
    }

    public void saveTimes(int times) {
        this.times = times;
    }

    public Map<String, Integer> getCarsNameMap() {
        return carsNameMap;
    }

    public Integer getTimes() {
        return times;
    }

    public void increasePosition(String carName) {
        int current = carsNameMap.get(carName);
        carsNameMap.put(carName, current + 1);
    }
}

package racingcar.server.port.out;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MemoryCarRepository implements CarRepository {
    private static final Map<String, CarDao> database = new HashMap<>();
    @Override
    public void save(List<CarDao> cars) {
        for (CarDao car : cars) {
            database.put(car.getName(),new CarEntity(car.getName(),car.getPosition()));
        }
    }

    @Override
    public List<CarDao> findAll() {
        return List.copyOf(database.values());
    }

}

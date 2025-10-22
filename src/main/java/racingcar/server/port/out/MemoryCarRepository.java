package racingcar.server.port.out;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MemoryCarRepository implements CarRepository {
    private Map<String,CarDao> database=new HashMap();
    @Override
    public void save(List<String> names) {
        for (String name : names) {
            database.put(name,new CarEntity(name));
        }
    }
}

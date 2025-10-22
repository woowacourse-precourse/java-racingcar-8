package racingcar.server.port.out;

import java.util.List;

public interface CarRepository {
    void save(List<CarDao> names);

    List<CarDao> findAll();
}

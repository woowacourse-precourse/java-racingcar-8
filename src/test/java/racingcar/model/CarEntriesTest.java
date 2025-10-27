package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CarEntries{
    private List<Car> cars;

    public CarEntries(){
        cars = new ArrayList<>();
    }

    public boolean addCar(Car car){
        return cars.add(car);
    }
}

public class CarEntriesTest {

    @Test
    void 자동차_목록에_차_저장_성공_테스트() {
        CarEntries carEntries = new CarEntries();

        assertThat(carEntries.addCar(new Car("mlre")))
                .isTrue();
    }
}

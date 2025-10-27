package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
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

    public List<Car> getMaxMovingCars(){
        int maxMoving = getMaxMoving();

        return cars.stream()
                .filter(car -> car.getMoving() == maxMoving)
                .toList();
    }

    private int getMaxMoving() {
        return cars.stream()
                .mapToInt(Car::getMoving)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("저장된 차들이 없습니다."));
    }
}

public class CarEntriesTest {

    @Test
    void 자동차_목록에_차_저장_성공_테스트() {
        CarEntries carEntries = new CarEntries();

        assertThat(carEntries.addCar(new Car("mlre")))
                .isTrue();
    }

    @Test
    void 자동차_목록에서_우승자_목록_찾기_성공_테스트(){
        CarEntries carEntries = new CarEntries();
        Car pobi = new Car("pobi");  //3
        Car woni = new Car("woni"); //5
        Car jun = new Car("jun");   // 5
        Car jason = new Car("jason"); // 1

        jason.addMoving();
        for(int i = 0; i < 5; i++){
            if(i < 3){
                pobi.addMoving();
            }
            woni.addMoving();
            jun.addMoving();
        }

        carEntries.addCar(pobi);
        carEntries.addCar(woni);
        carEntries.addCar(jun);
        carEntries.addCar(jason);

        List<Car> winners = carEntries.getMaxMovingCars();

        assertThat(winners)
                .isNotNull()
                .hasSize(2)
                .containsExactlyInAnyOrder(woni, jun);
    }

    @Test
    void 최대_이동거리_값_찾기_성공_테스트(){
        CarEntries carEntries = new CarEntries();
        Car pobi = new Car("pobi");  //6
        Car woni = new Car("woni"); //7
        Car jason = new Car("jason"); // 7

        for(int i = 0; i < 7; i++){
            if(i < 6){
                pobi.addMoving();
            }
            woni.addMoving();
            jason.addMoving();
        }

        carEntries.addCar(pobi);
        carEntries.addCar(woni);
        carEntries.addCar(jason);

        List<Car> winners = carEntries.getMaxMovingCars();

        assertThat(winners)
                .allMatch(car -> car.getMoving() == 7);
    }

    @Test
    void 빈_자동차_목록에서_값_찾기_시_에러_테스트(){
        CarEntries carEntries = new CarEntries();

        assertThatThrownBy(() -> carEntries.getMaxMovingCars())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("저장된 차들이 없습니다.");
    }
}

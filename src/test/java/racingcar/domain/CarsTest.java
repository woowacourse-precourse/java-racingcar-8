package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.util.MovableNumberGenerator;
import racingcar.domain.util.NotMovableNumberGenerator;

public class CarsTest {
    @Test
    void 같은_자동차를_가진_컬렉션은_같은_객체로_처리한다() {
        Car car1 = Car.create(CarName.from("KIA"),
                Distance.from(0),
                new MovableNumberGenerator());
        Car car2 = Car.create(CarName.from("FORD"),
                Distance.from(0),
                new MovableNumberGenerator());

        Cars cars = Cars.of(List.of(car1,car2));

        assertThat(cars).isEqualTo(Cars.of(List.of(car1, car2)));
    }

    @Test
    void 모든_자동차가_생성된_값에_따라_움직인다() {
        Car car1 = Car.create(CarName.from("KIA"),
                Distance.from(0),
                new MovableNumberGenerator());
        Car car2 = Car.create(CarName.from("FORD"),
                Distance.from(0),
                new NotMovableNumberGenerator());

        Cars cars = Cars.of(List.of(car1,car2));

        cars.moveAll();

        Car movedCar1 = Car.create(CarName.from("KIA"),
                Distance.from(1),
                new MovableNumberGenerator());

        assertThat(cars).isEqualTo(Cars.of(List.of(movedCar1, car2)));
    }

    @Test
    void 가장_멀리_이동한_차들을_반환한다() {
        Car car1 = Car.create(CarName.from("KIA"),
                Distance.from(4),
                new MovableNumberGenerator());
        Car car2 = Car.create(CarName.from("FORD"),
                Distance.from(5),
                new MovableNumberGenerator());
        Car car3 = Car.create(CarName.from("AUDI"),
                Distance.from(5),
                new MovableNumberGenerator());

        Cars cars = Cars.of(List.of(car1,car2,car3));
        Cars winners = Cars.of(List.of(car2,car3));

        assertThat(cars.findWinners()).isEqualTo(winners);
    }

    @Test
    void 현재_차들의_상태를_문자열로_반환한다() {
        Car car1 = Car.create(CarName.from("KIA"),
                Distance.from(3),
                new MovableNumberGenerator());
        Car car2 = Car.create(CarName.from("FORD"),
                Distance.from(4),
                new MovableNumberGenerator());
        Car car3 = Car.create(CarName.from("AUDI"),
                Distance.from(5),
                new MovableNumberGenerator());

        Cars cars = Cars.of(List.of(car1,car2,car3));

        assertThat(cars.toStates()).isEqualTo("KIA : ---\n FORD : ----\n AUDI : -----\n");
    }

    @Test
    void 차들의_이름을_문자열로_반환한다() {
        Car car1 = Car.create(CarName.from("KIA"),
                Distance.from(5),
                new MovableNumberGenerator());
        Car car2 = Car.create(CarName.from("FORD"),
                Distance.from(5),
                new MovableNumberGenerator());
        Car car3 = Car.create(CarName.from("AUDI"),
                Distance.from(5),
                new MovableNumberGenerator());

        Cars cars = Cars.of(List.of(car1,car2,car3));

        assertThat(cars.toNames()).isEqualTo("KIA, FORD, AUDI");
    }
}

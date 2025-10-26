package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

public class CarsTest {

    static class AlwaysMoveStrategy extends RandomMoveStrategy {
        @Override
        public boolean canMove() {
            return true;
        }
    }

    static class NeverMoveStrategy extends RandomMoveStrategy {
        @Override
        public boolean canMove() {
            return false;
        }
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외 발생")
    void 자동차_이름_중복시_예외() {
        assertSimpleTest(() -> {
            List<Car> duplicated = List.of(
                    new Car("pobi"),
                    new Car("pobi"),
                    new Car("woni")
            );

            assertThatThrownBy(() -> new Cars(duplicated))
                    .isInstanceOf(IllegalAccessError.class)
                    .hasMessageContaining("자동차 이름이 중복되었습니다.");
        });
    }

    @Test
    @DisplayName("모든 자동차가 moveAll() 호출 시 이동 전략에 따라 이동한다")
    void moveAll_전략에_따라_이동() {
        assertSimpleTest(() -> {
            List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
            Cars racingCars = new Cars(cars);

            racingCars.moveAll(new AlwaysMoveStrategy());

            assertThat(cars)
                    .allMatch(car -> car.getPosition() == 1);
        });
    }

    @Test
    @DisplayName("이동 불가능한 전략일 경우 모든 자동차가 이동하지 않는다")
    void moveAll_전략_false시_정지() {
        assertSimpleTest(() -> {
            List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
            Cars racingCars = new Cars(cars);

            racingCars.moveAll(new NeverMoveStrategy());

            assertThat(cars)
                    .allMatch(car -> car.getPosition() == 0);
        });
    }

    @Test
    @DisplayName("최대 위치를 가진 자동차를 우승자로 반환한다")
    void 우승자_한명_반환() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            Car woni = new Car("woni");

            pobi.move(true);
            Cars cars = new Cars(List.of(pobi, woni));

            List<Car> winners = cars.findWinners();
            assertThat(winners).extracting(Car::getName)
                    .containsExactly("pobi");
        });
    }

    @Test
    @DisplayName("동점일 경우 여러 우승자를 반환한다")
    void 우승자_여러명_반환() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            Car woni = new Car("woni");

            pobi.move(true);
            woni.move(true);

            Cars cars = new Cars(List.of(pobi, woni));

            List<Car> winners = cars.findWinners();
            assertThat(winners).extracting(Car::getName)
                    .containsExactlyInAnyOrder("pobi", "woni");
        });
    }

    @Test
    @DisplayName("getCars()는 불변 리스트를 반환한다")
    void getCars_불변성_확인() {
        assertSimpleTest(() -> {
            Cars cars = new Cars(List.of(new Car("pobi")));
            List<Car> carList = cars.getCars();

            assertThatThrownBy(() -> carList.add(new Car("woni")))
                    .isInstanceOf(UnsupportedOperationException.class);
        });
    }

}

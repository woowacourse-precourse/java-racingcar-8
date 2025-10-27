package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 중복_이름이_있는경우_예외발생() {

        Car car1 = Car.getInstance("momo");
        Car car2 = Car.getInstance("momo");
        Car car3 = Car.getInstance("harry");

        List<Car> carList = List.of(car1, car2, car3);

        assertThatThrownBy(() -> Cars.getInstance(carList))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 우승자_출력_1명() {

        Car pobi = Car.getInstance("pobi");
        Car woni = Car.getInstance("woni"); // 솔로 우승자
        Car harry = Car.getInstance("harry");
        Cars cars = Cars.getInstance(List.of(pobi, woni, harry));

        RandomStrategy randomStrategy = new RandomStrategy();

        // 랜덤 값을 3(pobi), 5(woni), 1(harry)로 고정
        assertRandomNumberInRangeTest(
                () -> {
                    cars.move(randomStrategy);

                    List<String> winners = cars.getWinners().stream()
                            .map(Car::getName)
                            .toList();
                    assertThat(winners).containsExactly("woni");
                },
                3, 5, 1
        );
    }

    @Test
    void 우승자_출력_공동우승() {
        Car pobi = Car.getInstance("pobi");
        Car woni = Car.getInstance("woni"); // 공동 우승자 1
        Car harry = Car.getInstance("harry"); // 공동 우승자 2
        Cars cars = Cars.getInstance(List.of(pobi, woni, harry));

        RandomStrategy randomStrategy = new RandomStrategy();

        // 랜덤 값을 1(pobi), 8(woni), 4(harry)로 고정
        assertRandomNumberInRangeTest(
                () -> {
                    cars.move(randomStrategy);

                    List<String> winners = cars.getWinners().stream()
                            .map(Car::getName)
                            .toList();

                    assertThat(winners).containsExactlyInAnyOrder("woni", "harry");
                },
                1, 8, 4 // 👈 반환될 랜덤 값 순서
        );
    }
}

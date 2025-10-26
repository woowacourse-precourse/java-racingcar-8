package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

public class CarsTest extends NsTest {

    @DisplayName("입력된 이름 목록으로 Cars를 생성한다.")
    @Test
    void create_cars_from_names() {
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        List<Car> carList = cars.getCars();
        assertThat(carList).hasSize(3);
        assertThat(carList.stream().map(Car::getName)).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @DisplayName("moveCars() 실행 시 각 Car는 주어진 랜덤 값에 따라 전진 또는 멈춘다.")
    @Test
    void move_cars_based_on_random_numbers() {
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars();
                    List<Car> movedCars = cars.getCars();
                    assertThat(movedCars.get(0).getPosition()).isEqualTo(1);
                    assertThat(movedCars.get(1).getPosition()).isEqualTo(0);
                    assertThat(movedCars.get(2).getPosition()).isEqualTo(1);
                },
                4, 3, 5
        );
    }

    @DisplayName("가장 멀리 전진한 자동차 이름 목록을 반환한다. (단일 우승)")
    @Test
    void get_winners_single() {
        List<String> names = List.of("a", "b", "c");
        Cars cars = new Cars(names);

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars();
                    assertRandomNumberInRangeTest(
                            () -> {
                                cars.moveCars();
                                assertThat(cars.getWinners()).containsExactly("a");
                            },
                            4, 1, 3
                    );
                },
                5, 2, 8
        );
    }

    @DisplayName("가장 멀리 전진한 자동차 이름 목록을 반환한다. (공동 우승)")
    @Test
    void get_winners_multiple() {
        List<String> names = List.of("pobi", "woni", "jun");
        Cars cars = new Cars(names);

        assertRandomNumberInRangeTest(
                () -> {
                    cars.moveCars();
                    assertRandomNumberInRangeTest(
                            () -> {
                                cars.moveCars();
                                assertRandomNumberInRangeTest(
                                        () -> {
                                            cars.moveCars();
                                            assertThat(cars.getWinners()).containsExactly("jun");
                                        },
                                        9, 7, 5
                                );
                            },
                            2, 9, 8
                    );
                },
                4, 3, 5
        );
    }

    @Override
    public void runMain() {
    }
}

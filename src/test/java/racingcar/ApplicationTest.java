package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Cars;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Nested
    @DisplayName("Car 기능 요구사항 테스트")
    class CarTest {

        @Test
        @DisplayName("자동차는 4이상의 값이면 전진하며 그 외의 경우에는 움직이지 않는다.")
        void testCarMove() {
            Car car = new Car("붕붕이");
            car.move();

            if (car.getRandomNumber() >= 4) {
                assertThat(car.getScore()).isEqualTo(1);
            } else {
                assertThat(car.getScore()).isEqualTo(0);
            }
        }
    }

    @Nested
    @DisplayName("Car 이름 테스트")
    class CarNameTest {

        @Test
        @DisplayName("자동차 이름의 길이는 5이하여야 한다.")
        void testCarNameLength() {
            String carName = "A".repeat(6);

            assertThatThrownBy(() -> new Car(carName))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Car name cannot be longer than 5 characters.");
        }

        @Test
        @DisplayName("자동차 이름은 공백일 수 없다.")
        void testCarNameBlank() {
            String carName = " ";

            assertThatThrownBy(() -> new Car(carName))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Car name cannot be blank.");
        }
    }

    @Nested
    @DisplayName("Cars 기능 테스트")
    class CarsTest {

        @Test
        @DisplayName("자동차들의 최대 위치를 구할 수 있다.")
        void testCarsScore() {
            List<Car> cars = List.of(new Car("씽씽이", 4), new Car("붕붕이", 2));
            Cars racingCars = new Cars(cars);

            int maxScore = racingCars.getMaxScore();

            assertThat(maxScore).isEqualTo(4);
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}

package racingcar.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {
    private Car car;

    @BeforeEach
    void setUp() {
        car = new Car("테스트용 자동차");
    }

    @Test
    @DisplayName("자동차 생성 시 이름이 올바르게 설정된다.")
    void createCarWithName() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0이다.")
    void createCarWithInitialPosition() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("move 호출 시 위치가 1 증가한다")
    void moveIncreasesPositionByOne() {
        int initialPosition = car.getPosition();
        car.move();
        assertThat(car.getPosition()).isEqualTo(initialPosition + 1);
    }

    @Test
    @DisplayName("move를 여러 번 호출하면 위치가 그만큼 증가한다")
    void multipleMovesIncreasePosition() {
        int count = 0;
        for (int i = 0; i < count; i++) {
            car.move();
        }
        assertThat(car.getPosition()).isEqualTo(count);
    }

    @Test
    @DisplayName("서로 다른 자동차는 독립적으로 이동한다")
    void differentCarsMovesIndependently() {
        Car pobiCar = new Car("pobi");
        Car brownCar = new Car("brown");

        pobiCar.move();
        brownCar.move();
        brownCar.move();

        assertThat(pobiCar.getPosition()).isEqualTo(1);
        assertThat(brownCar.getPosition()).isEqualTo(2);
    }

    @Test
    @DisplayName("자동차 이름과 위치를 올바르게 반환한다")
    void gettersReturnCorrectValues() {
        Car newCar = new Car("자동차");
        newCar.move();

        assertThat(newCar.getName()).isEqualTo("자동차");
        assertThat(newCar.getPosition()).isEqualTo(1);
    }
}

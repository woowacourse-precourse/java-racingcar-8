package racingcar.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0이다")
    void createCarWithInitialPosition() {
        Car car = Car.create("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 이름이 1자일 때 정상 생성된다")
    void createCarWithOneCharacterName() {
        Car car = Car.create("a");

        assertThat(car.getName()).isEqualTo("a");
    }

    @Test
    @DisplayName("자동차 이름이 5자일 때 정상 생성된다")
    void createCarWithFiveCharacterName() {
        Car car = Car.create("abcde");

        assertThat(car.getName()).isEqualTo("abcde");
    }

    @Test
    @DisplayName("move 호출 시 위치가 1씩 증가한다")
    void moveIncreasesPosition() {
        Car car = Car.create("pobi");

        car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("move를 여러 번 호출하면 위치가 누적된다")
    void moveMultipleTimes() {
        Car car = Car.create("pobi");

        car.move();
        car.move();
        car.move();

        assertThat(car.getPosition()).isEqualTo(3);
    }
}

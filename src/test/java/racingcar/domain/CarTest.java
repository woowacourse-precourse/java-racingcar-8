package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Car 단위 테스트")
public class CarTest {

    @Test
    @DisplayName("생성 시 점수는 progress(초기값: \"\")의 길이이므로 0을 반환한다")
    void init_scoreIsZero() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getScore()).isZero();
    }

    @Nested
    @DisplayName("move(int random) 동작")
    class MoveTest {

        @ParameterizedTest(name = "랜덤값 {0} ->  4 미만이면 전진하지 않는다")
        @ValueSource(ints = {0, 1, 2, 3})
        void notMove_whenRandomLessThan4(int random) {
            Car car = new Car("pobi");
            car.move(random);
            assertThat(car.getScore()).isZero();
        }

        @ParameterizedTest(name = "랜덤값 {0} -> 4 이상이면 전진한다")
        @ValueSource(ints = {4, 5, 6, 7, 8, 9})
        void move_whenRandomGte4(int random) {
            Car car = new Car("pobi");
            car.move(random);
            assertThat(car.getScore()).isEqualTo(1);
        }

        @Test
        @DisplayName("여러 번 호출 시 누적 전진한다")
        void move_accumulates() {
            Car car = new Car("pobi");
            car.move(4);    // +1 => progress = "-", score = 1
            car.move(5);    // +1 => progress = "--", score = 2
            car.move(3);    // +0 => progress = "--", score = 2
            assertThat(car.getProgress()).isEqualTo("--");
            assertThat(car.getScore()).isEqualTo(2);
        }

    }
}

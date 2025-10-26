package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {
    @Test
    @DisplayName("자동차 이름이 null 또는 공백일 경우 예외 발생")
    void 이름이_null_또는_공백이면_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> new Car(null))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("비어 있을 수 없습니다.");

            assertThatThrownBy(() -> new Car(" "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("비어 있을 수 없습니다.");
        });
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과할 경우 예외 발생")
    void 이름이_5자_초과면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Car("abcdef"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("5자 이하이어야 합니다.")
        );
    }

    @Test
    @DisplayName("정상 이름으로 자동차가 생성된다")
    void 정상_이름_자동차_생성() {
        assertSimpleTest(() -> {
            Car car = new Car("pobi");
            assertThat(car.getName()).isEqualTo("pobi");
            assertThat(car.getPosition()).isZero();
        });
    }

    @Test
    @DisplayName("이동하지 않으면 위치는 그대로 유지된다")
    void 이동하지_않으면_위치_유지() {
        assertSimpleTest(() -> {
            Car car = new Car("pobi");
            car.move(false);
            assertThat(car.getPosition()).isZero();
        });
    }

    @Test
    @DisplayName("이동 가능한 경우 위치가 1 증가한다")
    void 이동가능_위치_증가() {
        assertSimpleTest(() -> {
            Car car = new Car("pobi");
            car.move(true);
            assertThat(car.getPosition()).isEqualTo(1);
        });
    }

    @Test
    @DisplayName("여러 번 이동 가능한 경우 누적 위치가 증가한다")
    void 여러번_이동시_누적_위치_증가() {
        assertSimpleTest(() -> {
            Car car = new Car("pobi");
            car.move(true);
            car.move(true);
            car.move(false);
            car.move(true);
            assertThat(car.getPosition()).isEqualTo(3);
        });
    }
}

package racingcar.model;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInListTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarTest {
    private static final int MOVE_FORWARD = 4;
    private static final int STOP = 3;

    private Car car;

    @BeforeEach
    void setUp() {
        car = new Car("pobi");
    }

    @Test
    void 초기상태() {
        // when
        String display = car.getPositionDisplay();

        // then
        assertThat(display).isEqualTo("pobi : ");
    }

    @Test
    void 이동_1회_성공() {
        String expected = "pobi : -";

        // given & when
        assertRandomNumberInListTest(() -> car.tryMove(), MOVE_FORWARD);

        // then
        assertThat(car.getPositionDisplay()).isEqualTo(expected);
    }

    @Test
    void 이동_1회_실패() {
        String expected = "pobi : ";

        // given & when
        assertRandomNumberInListTest(() -> car.tryMove(), STOP);

        // then
        assertThat(car.getPositionDisplay()).isEqualTo(expected);
    }

    @Test
    void 이동_2회_성공() {
        String expected = "pobi : --";

        // given & when
        for (int i = 0; i < 2; i++) {
            assertRandomNumberInListTest(() -> car.tryMove(), MOVE_FORWARD);
        }

        // then
        assertThat(car.getPositionDisplay()).isEqualTo(expected);
    }
}

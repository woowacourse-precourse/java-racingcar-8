package racingcar.domain.car;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("자동차 위치 테스트")
public class PositionTest {

    @Test
    @DisplayName("자동차 위치를 비교한다.")
    public void testEqualMethod() {
        Position position1 = Position.from(1);
        Position position2 = Position.from(1);

        Assertions.assertThat(position1).isEqualTo(position2);
    }

    @Test
    @DisplayName("자동차 전진 메서드를 테스트한다.")
    public void testMoveMethod() {
        Position position = Position.from(1).move();
        Position nextPosition = Position.from(2);
        Assertions.assertThat(position).isEqualTo(nextPosition);
    }

}

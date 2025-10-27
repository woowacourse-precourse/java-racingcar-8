package racingcar;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Cars 이름 중복 검증 테스트")
class RacingCarsTest {

    @Test
    @DisplayName("이름이 중복될 경우 예외 발생")
    void duplicateNamesThrowsException() {
        assertThatThrownBy(() -> new RacingCars(List.of(
                new Car("pobi"),
                new Car("pobi")
        )))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }
}

package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Player 테스트")
public class PlayerTest {

    @Nested
    @DisplayName("입력받은 player 이름 검증")
    class NameValidation {

        @ParameterizedTest
        @ValueSource(strings = {"a", "ef", "qwer"})
        void validNamePlayerCheckTest(String validName) {
            Player p = new Player(validName, 0);

            assertThat(p.getName()).isEqualTo(validName);
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {" ", "abcdef"})
        @DisplayName("player 이름에 공백, null, 6글자 이상이 들어올 경우 예외가 발생")
        void invalidNamePlayerCheckTest(String invalidName) {
            assertThatThrownBy(() -> new Player(invalidName, 0))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("player의 move 메서드 검증")
    class MoveValidation {

        @Test
        @DisplayName("move() 호출 시 player의 moved 값이 1씩 증가")
        void playerMoveCheckTest() {
            Player p = new Player("a", 0);

            assertThat(p.getMoved()).isZero();
            p.move();

            assertThat(p.getMoved()).isEqualTo(1);
        }
    }
}

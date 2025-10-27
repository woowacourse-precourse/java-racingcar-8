package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameCountTest {

    @Test
    @DisplayName("양의 정수를 입력하면 정상 생성된다")
    void 정상_생성() {
        GameCount count = GameCount.from("5");

        assertThat(count.getValue()).isEqualTo(5);
    }

    @Test
    @DisplayName("0은 허용되지 않는다")
    void 영_횟수_에러() {
        assertThatThrownBy(() -> GameCount.from("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("음수는 허용되지 않는다")
    void 음수_에러() {
        assertThatThrownBy(() -> GameCount.from("-1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자열은 거부된다")
    void 문자열_에러() {
        assertThatThrownBy(() -> GameCount.from("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null은 거부된다")
    void null_에러() {
        assertThatThrownBy(() -> GameCount.from(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열은 거부된다")
    void 빈문자열_에러() {
        assertThatThrownBy(() -> GameCount.from(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백만 있는 문자열도 거부된다")
    void 공백_에러() {
        assertThatThrownBy(() -> GameCount.from("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
package racingcar.support;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class MoveCountParserTest {

    private final MoveCountParser parser = new MoveCountParser();

    @Test
    void 정수_입력_테스트() {
        int v = parser.parse("5");
        assertThat(v).isEqualTo(5);
    }

    @Test
    void 공백_입력_테스트() {
        int v = parser.parse("  3  ");
        assertThat(v).isEqualTo(3);
    }

    @Test
    void 빈_입력값_테스트() {
        assertThatThrownBy(() -> parser.parse(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이동 횟수를 입력");
    }

    @Test
    void 문자_입력_테스트() {
        assertThatThrownBy(() -> parser.parse("five"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만");
    }

    @Test
    void 소수_지수_입력_테스트() {
        assertThatThrownBy(() -> parser.parse("2.5"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> parser.parse("1e2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 음수_0_입력_테스트() {
        assertThatThrownBy(() -> parser.parse("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 정수");
        assertThatThrownBy(() -> parser.parse("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 정수");
    }
}

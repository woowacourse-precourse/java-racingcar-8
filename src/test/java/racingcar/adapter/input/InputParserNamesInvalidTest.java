package racingcar.adapter.input;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;

class InputParserNamesInvalidTest {
    @Test
    void 연속_콤마는_예외() {
        assertThatThrownBy(() -> InputParser.parseNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 선행_콤마는_예외() {
        assertThatThrownBy(() -> InputParser.parseNames(",pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 후행_콤마는_예외() {
        assertThatThrownBy(() -> InputParser.parseNames("pobi,"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 중복_이름은_예외() {
        assertThatThrownBy(() -> InputParser.parseNames("pobi,woni,pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 이름_길이_6자_이상_예외() {
        assertThatThrownBy(() -> InputParser.parseNames("foobar"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 빈_문자열_입력_예외() {
        assertThatThrownBy(() -> InputParser.parseNames("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
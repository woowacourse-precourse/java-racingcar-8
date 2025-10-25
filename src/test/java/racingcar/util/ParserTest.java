package racingcar.util;

import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ParserTest {
    Parser parser = new Parser();

    @Test
    void 시도할_횟수_파싱_테스트() {
        assertSimpleTest(() -> {
            long result = parser.parseTrialCount("12");
            assertThat(result).isEqualTo(12L);
        });
    }

    @Test
    void 잘못된_횟수_입력_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.parseTrialCount("a");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }
}

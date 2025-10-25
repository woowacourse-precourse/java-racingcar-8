package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class SpliterTest {
    Spliter spliter = new Spliter();

    @Test
    void 자동차_이름_문자열_리스트_반환_테스트() {
        assertSimpleTest(() -> {
            List<String> carNames = spliter.splitCarNames("진욱,지눅,지눌");
            assertThat(carNames).containsExactly("진욱", "지눅", "지눌");
        });
    }
}

package racingcar.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RacingcarTest {

    @Test
    void 자동차_이름_5자_초과_오류처리() {
        String names = "pobi,woni,iAmException\n";
        assertThatThrownBy(() -> new Racingcar(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("iAmException");
    }

}


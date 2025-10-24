package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.hexagon.domain.Name.of;

import org.junit.jupiter.api.Test;

public class NamesTest {

    @Test
    void 중복추가시_오류() {
        Names names = new Names();
        names.append(of("John"));

        assertThatThrownBy(() -> names.append(of("John")));
    }
}

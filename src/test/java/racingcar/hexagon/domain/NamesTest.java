package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class NamesTest {

    @Test
    void 중복추가시_오류() {
        Names names = new Names();
        names.add(new Name("John"));

        assertThatThrownBy(() -> names.add(new Name("John")));
    }
}

package racingcar.model;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NameTest {

    @Test
    @DisplayName("이름 생성")
    void createName() {
        Name name = new Name("young");

        assertThat(name.getValue()).isEqualTo("young");
    }

    @Test
    @DisplayName("예외 - 빈 이름 생성")
    void createEmptyName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Name(""))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - null 이름 생성")
    void createNullName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Name(null))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - 6글자 이상의 이름 생성")
    void createLongName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new Name("youngseo"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}

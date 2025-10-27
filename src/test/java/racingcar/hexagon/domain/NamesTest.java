package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class NamesTest {

    @Test
    void 중복추가시_오류() {
        Names names = new Names().add(new Name("John"));

        assertThatThrownBy(() -> names.add(new Name("John")));
    }

    @Test
    void 객체조작시_불변성검증() {
        Names names = new Names();
        Names added = names.add(new Name("John"));

        assertThat(names).isNotEqualTo(added);
    }

    @Test
    void 동등성검증() {
        Names names1 = new Names().add(new Name("John"));
        Names names2 = new Names().add(new Name("John"));

        assertThat(names1).isEqualTo(names2);
    }

    @Test
    void 동등성검증2() {
        Names names1 = new Names().add(new Name("John")).add(new Name("Arya"));
        Names names2 = new Names().add(new Name("Arya")).add(new Name("John"));

        assertThat(names1).isNotEqualTo(names2);
    }

    @Test
    void 해쉬코드_검증3() {
        Names names1 = new Names().add(new Name("John")).add(new Name("Arya"));
        Names names2 = new Names().add(new Name("John")).add(new Name("Arya"));

        assertThat(names1.hashCode()).isEqualTo(names2.hashCode());
    }

    @Test
    void 문자변환() {
        Names names = new Names().add(new Name("John")).add(new Name("Arya"));

        String string = names.toString();

        assertThat(string).contains(new Name("John").toString());
        assertThat(string).contains(new Name("Arya").toString());
    }

}

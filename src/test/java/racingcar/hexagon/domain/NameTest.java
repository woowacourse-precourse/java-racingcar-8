package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class NameTest {

    @Test
    void 잘못된이름_예외발생() {
        List<String> badNames = new ArrayList<>();
        badNames.add("");
        badNames.add(" ");
        badNames.add("5자를초과함");

        for (String badName : badNames) {
            assertThatThrownBy(() -> new Name(badName))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

}
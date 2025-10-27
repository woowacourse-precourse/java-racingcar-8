package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameTest {
    @Test
    @DisplayName("정상적인 이름이면 CarName 객체가 생성된다")
    void validName_createsCarName() {
        String validName = "pobi";
        CarName carName = new CarName(validName);
        assertThat(carName.getCarName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("이름이 5자를 초과하면 예외가 발생한다")
    void nameLongerThanFive_throwsException() {
        String longName = "abcdef";
        assertThatThrownBy(() -> new CarName(longName))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 비어 있으면 예외가 발생한다")
    void emptyName_throwsException() {
        String empty = "";
        assertThatThrownBy(() -> new CarName(empty))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 공백만 포함하면 예외가 발생한다")
    void blankName_throwsException() {
        String blank = "   ";
        assertThatThrownBy(() -> new CarName(blank))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 null이면 예외가 발생한다")
    void nullName_throwsException() {
        String nullName = null;
        assertThatThrownBy(() -> new CarName(nullName))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

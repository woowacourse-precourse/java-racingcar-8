package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class CarNameTest {

    @Test
    void carName_TooLongName() {
        assertThatThrownBy(() -> new CarName("PobiPobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 1자 이상 5자 이하여야 합니다");
    }

    @Test
    void carName_TooShortName() {
        assertThatThrownBy(() -> new CarName(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백 이름은 허용되지 않습니다");
    }

    @Test
    void carName_Null() {
        assertThatThrownBy(() -> new CarName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백 이름은 허용되지 않습니다");
    }

    @ParameterizedTest
    @ValueSource(strings = {"Pobi", "woni", "jun", "jun12", "!@#$%"})
    void carName_Success(String carName) {
        assertDoesNotThrow(() -> new CarName(carName));
    }

   @Test
   void equalsTest() {
       CarName carName = new CarName("Pobi");
       CarName sameCarName = new CarName("Pobi");
       CarName diffCarName = new CarName("boPi");

       assertThat(carName.equals(sameCarName)).isTrue();
       assertThat(carName.equals(diffCarName)).isFalse();
   }
}
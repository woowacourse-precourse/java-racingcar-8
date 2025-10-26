package validation;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarValidationTest {

    private final CarValidation carValidation = new CarValidation();

    @DisplayName("사용자 이름이 1글자 이상 ~ 5글자 이하인지 검사하는 함수")
    @Test
    void isValidName() {
        // given
        String validName1 = "car1";
        String validName2 = "c2";
        String validName3 = "car33";

        String invalidName1 = "";
        String invalidName2 = "carcar";

        // when
        // then
        Assertions.assertThat(carValidation.isValidName(validName1)).isTrue();
        Assertions.assertThat(carValidation.isValidName(validName2)).isTrue();
        Assertions.assertThat(carValidation.isValidName(validName3)).isTrue();

        Assertions.assertThatThrownBy(() -> carValidation.isValidName(invalidName1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("name is ");

        Assertions.assertThatThrownBy(() -> carValidation.isValidName(invalidName2))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("name is carcar");
    }
}
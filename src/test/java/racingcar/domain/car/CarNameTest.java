package racingcar.domain.car;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static racingcar.message.ErrorMessage.CAR_NAME_IS_NOT_BLANK;
import static racingcar.message.ErrorMessage.CAR_NAME_MAX_LENGTH_IS_5;

@DisplayName("자동차 이름 생성 테스트")
public class CarNameTest {

    @Test
    @DisplayName("자동차 이름 길이는 5를 넘을 수 없다.")
    public void shouldExceptionWhenCarNameLengthIsOutOfRange() {
        Assertions.assertThatThrownBy(() -> {
            String carName = "abcdefg";
            CarName.from(carName);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CAR_NAME_MAX_LENGTH_IS_5.getMessage());
    }

    @Test
    @DisplayName("자동차 이름은 빈 문자열일 수 없다.")
    public void shouldExceptionWhenCarNameIsBlank() {
        Assertions.assertThatThrownBy(() -> {
                    String carName = "";
                    CarName.from(carName);
                }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CAR_NAME_IS_NOT_BLANK.getMessage());
    }

    @Test
    @DisplayName("자동차 이름의 좌우 공백은 제거한다.")
    public void shouldTrimWhenCarNameIsBlank() {
        String name = "  test  ";
        CarName carName = CarName.from(name);
        Assertions.assertThat(carName.toString())
                .isEqualTo(name.trim());
    }

}

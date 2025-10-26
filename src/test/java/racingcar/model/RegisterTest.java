package racingcar.model;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DisplayName("Register")
class RegisterTest {

    @Test
    @DisplayName("자동차 이름 리스트로 자동차 객체 리스트를 생성한다")
    void createCars() {
        // given
        List<String> carNames = List.of("pobi", "woni", "jun");
        Register register = new Register(carNames);

        // when
        List<Car> cars = register.createCars();

        // then
        assertThat(cars)
                .extracting("name")
                .containsExactly("pobi", "woni", "jun");
    }

    @DisplayName("자동차 이름이 공백이거나 입력되지 않을 경우 예외를 던진다")
    @ParameterizedTest(name = "입력값: {0}")
    @MethodSource("invalidCarNameLists")
    void registerWithInvalidCarNames(List<String> carNames) {
        // when & then
        assertThatThrownBy(() -> new Register(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    static Stream<List<String>> invalidCarNameLists() {
        return Stream.of(
                List.of(""),
                List.of("pobi", " ", "jun")
        );
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과할 경우 예외를 던진다")
    void registerWithTooLongName() {
        // given
        List<String> carNames = List.of("pobi", "javaji", "jun");

        // when & then
        assertThatThrownBy(() -> new Register(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이상으로 지정할 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름 중 중복이 존재할 경우 예외를 던진다")
    void registerWithDuplicatedNames() {
        // given
        List<String> carNames = List.of("pobi", "woni", "pobi");

        // when & then
        assertThatThrownBy(() -> new Register(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복으로 지정할 수 없습니다.");
    }

    @Test
    @DisplayName("자동차가 2대 미만일 경우 예외를 던진다")
    void registerWithOnlyOneCar() {
        // given
        List<String> carNames = List.of("pobi");

        // when & then
        assertThatThrownBy(() -> new Register(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 최소 2대 이상이어야 합니다.");
    }
}

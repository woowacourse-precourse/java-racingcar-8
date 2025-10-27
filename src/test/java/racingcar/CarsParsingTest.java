package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;

import static org.assertj.core.api.Assertions.*;

public class CarsParsingTest {

    @Test
    @DisplayName("쉼표로 구분된 자동차 이름을 파싱하고 공백을 제거한다")
    void parseCommaSeparatedNames() {
        Cars cars = Cars.fromCommaSeparated(" pobi , woni, jun ");
        assertThat(cars.values()).extracting(c -> c.getName())
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("빈 입력은 예외가 발생한다")
    void nullOrEmptyInputThrows() {
        assertThatThrownBy(() -> Cars.fromCommaSeparated(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Cars.fromCommaSeparated(" , , "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 5자를 초과하면 예외가 발생한다")
    void nameTooLongThrows() {
        assertThatThrownBy(() -> Cars.fromCommaSeparated("pobiislong, woni"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복 이름이 있으면 예외가 발생한다")
    void duplicateNameThrows() {
        assertThatThrownBy(() -> Cars.fromCommaSeparated("pobi,pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
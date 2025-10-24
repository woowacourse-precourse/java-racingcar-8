package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

class SeparatorsTest {
    @Test
    @DisplayName("중복 없는 자동차 이름 리스트를 Car 리스트로 변환한다")
    void createCarsWithoutDuplicates() {
        List<String> names = List.of("하하", "후후", "히히");

        List<Car> cars = Separators.Car(names);

        assertThat(cars).hasSize(3).extracting(Car::getName).containsExactly("하하", "후후", "히히");
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외가 발생한다")
    void throwExceptionWhenDuplicateNames() {
        List<String> names = List.of("하하", "후후", "하하");

        assertThatThrownBy(() -> Separators.Car(names)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백 및 빈 이름을 제거한다")
    void deleteEmptyNames() {
        String input = "하하, 후후,히히";

        List<String> result = Separators.deleteEmpty(input);

        assertThat(result).containsExactly("하하", "후후", "히히");
    }

    @Test
    @DisplayName("빈 문자열만 입력해도 빈 리스트를 반환한다")
    void returnEmptyListWhenOnlyEmptyNames() {
        String input = ",,,,";

        List<String> result = Separators.deleteEmpty(input);

        assertThat(result).isEmpty();
    }
}
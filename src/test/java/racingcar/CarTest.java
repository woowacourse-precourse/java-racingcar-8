package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Car 이름 검증 테스트")
class CarTest {

    @Test
    @DisplayName("정상 입력: pobi,woni,jun 은 각각 3대의 Car 생성")
    void validCarName() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        assertThat(car1.name()).isEqualTo("pobi");
        assertThat(car2.name()).isEqualTo("woni");
        assertThat(car3.name()).isEqualTo("jun");
    }

    @Test
    @DisplayName("이름이 5자 초과일 경우 예외 발생")
    void nameExceedsMaxLength() {
        assertThatThrownBy(() -> new Car("pobizz"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 5자 이하");
    }

    @Test
    @DisplayName("공백 포함 입력은 trim 처리되어야 함")
    void nameWithWhitespace() {
        Car car = new Car("  pobi  ");
        assertThat(car.name()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("이름이 빈 문자열이면 예외 발생")
    void emptyNameThrowsException() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있을 수 없습니다.");
    }

    @Test
    @DisplayName("null 이름 입력 시 예외 발생")
    void nullNameThrowsException() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 비어 있을 수 없습니다.");
    }

    @Test
    @DisplayName("한글 5글자는 허용")
    void allowFiveKoreanCharacters() {
        assertThatCode(() -> new Car("가나다라마")) // 5자
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이모지 5개는 허용")
    void allowFiveEmojis() {
        assertThatCode(() -> new Car("🚗🚗🚗🚗🚗")) // 5 code points
                .doesNotThrowAnyException();
    }
}

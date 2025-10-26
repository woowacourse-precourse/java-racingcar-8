package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameTest {

    @Test
    @DisplayName("이름은 공백 제거 후 1~5자 범위를 벗어나면 예외")
    void validate_length_and_blank() {
        assertThatThrownBy(() -> new CarName(null))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new CarName("   "))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new CarName("abcdef")) // 6자
                .isInstanceOf(IllegalArgumentException.class);

        // 정상 케이스
        assertThat(new CarName(" pobi ").value()).isEqualTo("pobi");
        assertThat(new CarName("jun").value()).isEqualTo("jun");
    }

    @Test
    @DisplayName("non-printable 문자(제어문자)가 포함되면 예외 발생")
    void nonPrintable_character_throws() {
        assertThatThrownBy(() -> new CarName("po\tbi")) // 탭 포함
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CarName("po\nbi")) // 줄바꿈 포함
                .isInstanceOf(IllegalArgumentException.class);
    }


}

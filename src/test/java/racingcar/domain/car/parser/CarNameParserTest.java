package racingcar.domain.car.parser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.CarName;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameParserTest {
    
    private final CarNameParser parser = new CarNameParser();

    @DisplayName("쉼표로 구분된 자동차 이름들을 파싱한다")
    @Test
    void should_ParseCarNames_When_InputHasCommaDelimiter() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<CarName> result = parser.parse(input);

        // then
        assertThat(result).hasSize(3);
        assertThat(result.get(0).toString()).isEqualTo("pobi");
        assertThat(result.get(1).toString()).isEqualTo("woni");
        assertThat(result.get(2).toString()).isEqualTo("jun");
    }

    @DisplayName("단일 자동차 이름을 파싱한다")
    @Test
    void should_ParseCarName_When_InputHasNoComma() {
        // given
        String input = "pobi";

        // when
        List<CarName> result = parser.parse(input);

        // then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).toString()).isEqualTo("pobi");
    }

    @DisplayName("5자를 초과하는 이름이 포함되면 예외가 발생한다")
    @Test
    void should_ThrowException_When_NameExceedsFiveCharacters() {
        // given
        String input = "pobi,woni,aaaaaa";

        // when & then
        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("빈 문자열이 포함되면 예외가 발생한다")
    @Test
    void should_ThrowException_When_InputContainsEmptyString() {
        // given
        String input = "pobi,,jun";

        // when & then
        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("빈 입력이면 빈 이름으로 예외가 발생한다")
    @Test
    void should_ThrowException_When_InputIsEmpty() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}


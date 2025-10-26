package racingcar.support;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NamesParserTest {

    @Test
    @DisplayName("쉼표로 구분된 이름을 트림 후 Car 리스트로 변환한다")
    void parse_basic_trimmed() {
        List<Car> cars = NamesParser.parse("  pobi , woni ,jun ");
        assertEquals(3, cars.size());
        assertEquals("pobi", cars.get(0).getName());
        assertEquals("woni", cars.get(1).getName());
        assertEquals("jun", cars.get(2).getName());
    }

    @Test
    @DisplayName("빈 토큰(,,)이 있으면 예외")
    void parse_empty_token_throws() {
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse("pobi,,jun"));
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse(",pobi"));
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse("pobi,"));
    }

    @Test
    @DisplayName("중복 이름이 있으면 예외")
    void parse_duplicate_throws() {
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse("pobi,woni,pobi"));
    }

    @Test
    @DisplayName("입력이 비었거나 공백뿐이면 예외")
    void parse_blank_input_throws() {
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse(""));
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse("   "));
    }

    @Test
    @DisplayName("null 입력은 예외")
    void parse_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse(null));
    }

    @Test
    @DisplayName("이름 길이 6자 이상이면 예외(Name 검증 위임)")
    void parse_name_over5_throws() {
        assertThrows(IllegalArgumentException.class, () -> NamesParser.parse("pobi,junwoo"));
    }
}


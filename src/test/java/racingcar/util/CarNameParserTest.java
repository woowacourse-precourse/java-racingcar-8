package racingcar.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarNameParserTest {

    private CarNameParser carNameParser;

    @BeforeEach
    void setUp() {
        this.carNameParser = new CarNameParser();
    }

    /**
     * 정상 테스트 케이스
     */
    @Test
    void 단일_이름() {
        //given
        String input = "pobi";
        List<String> expected = List.of("pobi");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 복수_이름() {
        //given
        String input = "pobi,jun,woni";
        List<String> expected = List.of("pobi", "jun", "woni");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 이름_앞뒤_공백() {
        //given
        String input = " pobi , woni ";
        List<String> expected = List.of("pobi", "woni");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    /**
     * 예외 테스트 케이스
     */
    @Test
    void 빈_문자열() {
        //given
        String input = "";
        List<String> expected = List.of("");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 빈_이름() {
        //given
        String input = "pobi,,woni";
        List<String> expected = List.of("pobi", "", "woni");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 이름_공백() {
        //given
        String input = "pobi,   ,woni";
        List<String> expected = List.of("pobi", "", "woni");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 이름_구분자_연속() {
        //given
        String input = "pobi,,,woni";
        List<String> expected = List.of("pobi", "", "", "woni");

        //when
        List<String> result = carNameParser.parse(input);

        //then
        assertThat(result).isEqualTo(expected);
    }
}

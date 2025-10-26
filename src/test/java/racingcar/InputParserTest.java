package racingcar;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

public class InputParserTest {

    private static InputParser toTest;

    @BeforeAll
    public static void setupTest() {
        toTest = new InputParser();
    }


    @Test
    public void carNameParseTest() {
        assertThat(toTest.parseCarName("pobi,rupy,eddie"))
                .hasSize(3)
                .contains("pobi")
                .contains("rupy")
                .contains("eddie");
    }

    @Test
    public void checkCarNameLength() {
        String testInput = "pobieee";
        Throwable thrown = catchThrowable(() -> toTest.parseCarName(testInput));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NAME_TOO_LONG);
    }

    @Test
    public void checkCarNameIsBlank(){
        String testInput = "pobi, ,loopy";
        Throwable thrown = catchThrowable(() -> toTest.parseCarName(testInput));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NAME_IS_BLANK);
    }

    @Test
    public void checkCommasInARow(){
        String testInput = "pobi,,loopy";
        Throwable thrown = catchThrowable(() -> toTest.parseCarName(testInput));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.COMMAS_IN_A_ROW);
    }
    @Test
    public void checkStartsOrEndsWithComma(){
        String inputStartsWithComma = ",pobi,loopy";
        Throwable thrown = catchThrowable(() -> toTest.parseCarName(inputStartsWithComma ));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.COMMA_IN_WRONG_PLACE);

        String inputEndsWithComma= "pobi,loopy,";
        thrown = catchThrowable(() -> toTest.parseCarName(inputEndsWithComma));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.COMMA_IN_WRONG_PLACE);
    }
}

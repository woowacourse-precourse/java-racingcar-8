package racingcar;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Test
    public void checkForDuplicateName(){
        String duplicateNameInput = "pobi,pobi";
        Throwable thrown = catchThrowable(() -> toTest.parseCarName(duplicateNameInput));
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.DUPLICATE_NAME);
    }

    @Test
    public void checkRoundCountParser() {
        String roundCountInput = "3";

        assertThat(toTest.parseRoundCount((roundCountInput)))
                .isEqualTo(3);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1.0","testtest"})
    public void checkRoundCountParseRejectsNonInteger(String roundCountInput) {
        Throwable thrown = catchThrowable(() -> toTest.parseRoundCount(roundCountInput));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.ROUND_COUNT_INPUT_NOT_INTEGER);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0","-1"})
    public void checkRoundCountParseRejectsNonPositive(String roundCountInput) {
        Throwable thrown = catchThrowable(() -> toTest.parseRoundCount(roundCountInput));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.ROUND_COUNT_NOT_POSITIVE);
    }
}

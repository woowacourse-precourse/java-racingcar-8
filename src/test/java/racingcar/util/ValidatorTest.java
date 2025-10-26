package racingcar.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {


    @Test
    @DisplayName("입력이 쉼표(,)로 끝나는 경우 예외 발생")
    void 입력이_쉼표로_끝나는_경우_예외_발생() {

        //given
        String input = "heeun,aa.bb,";

        //when
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );

        //then
        Assertions.assertEquals("입력 형식이 맞지 않습니다.", e.getMessage());
    }


    @Test
    @DisplayName("입력이 쉼표(,)로 시작하는 경우 예외 발생")
    void 입력이_쉼표로_시작하는_경우_예외_발생() {
        //given
        String input = ",heeun,aa.bb";

        //when & then
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );

        Assertions.assertEquals("입력 형식이 맞지 않습니다.", e.getMessage());
    }


    @Test
    @DisplayName("쉼표(,)중간에 공백이 있는 경우 예외 발생")
    void 쉼표_중간에_공백이_있는_경우_예외_발생() {
        //given
        String input = "heeun,,aa,bb";
        //when & then
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );

        Assertions.assertEquals("입력 형식이 맞지 않습니다.", e.getMessage());
    }


    @Test
    @DisplayName("자동차 이름이 5자 초과일 경우 예외 발생")
    void 자동차_이름이_5자_초과일_경우_예외_발생() {
        //given
        String input = "heeeeeun,aa,bb";
        //when & then
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputLength(input)
        );

        Assertions.assertEquals("자동차 이름은 5자 이하만 가능합니다.", e.getMessage());
    }







}
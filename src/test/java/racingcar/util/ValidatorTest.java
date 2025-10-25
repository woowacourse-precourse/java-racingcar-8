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

        //when & then
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );
    }


    @Test
    @DisplayName("입력이 쉼표(,)로 시작하는 경우 예외 발생")
    void 입력이_쉼표로_시작하는_경우_예외_발생() {
        //given
        String input = ",heeun,aa.bb";

        //when & then
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );
    }


    @Test
    @DisplayName("쉼표(,)중간에 공백이 있는 경우 예외 발생")
    void 쉼표_중간에_공백이_있는_경우_예외_발생() {
        //given
        String input = "heeun,,aa,bb";
        //when & then
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> Validator.validateInputPattern(input)
        );
    }







}
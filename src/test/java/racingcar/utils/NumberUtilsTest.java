package racingcar.utils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NumberUtilsTest {


    @Test
    void Long변환_성공(){
        String input = "3";

        long value = NumberUtils.toLong(input);

        assertThat(value).isEqualTo(3L);
    }

    @Test
    void 변환_실패(){
        assertThatIllegalArgumentException().isThrownBy(()->NumberUtils.toLong("b"));
    }
}
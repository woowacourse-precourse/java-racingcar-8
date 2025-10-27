package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class ReadUtilTest {
    @Test
    void 문자열_쉼표구분_성공_테스트() {
        String input = "heo,ew,wkthvw";

        String[] expectedResult = {"heo","ew","wkthvw"};

        assertThat(ReadUtil.splitNames(input))
                .isEqualTo(expectedResult);
    }

    @Test
    void 문자열_쉼표구분_없음_에러_테스트(){
        String input = "efl.werws.erer";

        assertThatThrownBy(()-> ReadUtil.splitNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 쉼표로 구분되어야 합니다.");
    }
}

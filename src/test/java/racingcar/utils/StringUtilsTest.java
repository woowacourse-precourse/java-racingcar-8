package racingcar.utils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class StringUtilsTest {

    @Test
    void 문자분리() {
        String input = "우테코,화이팅";

        List<String> result = StringUtils.split(input);

        assertThat(result).containsAll(List.of("우테코","화이팅"));
    }

    @Test
    void 구분자지정_문자분리() {
        String input = "우테코,화이팅:입니다";

        List<String> result = StringUtils.split(input,":");

        assertThat(result).containsAll(List.of("우테코,화이팅","입니다"));
    }
}
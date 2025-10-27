package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReadUtil{
    public static String[] splitNames(String cars){
        return cars.split(",");
    }
}

public class ReadUtilTest {
    @Test
    void 문자열_쉼표구분_성공_테스트() {
        String input = "heo,ew,wkthvw";

        String[] expectedResult = {"heo","ew","wkthvw"};

        assertThat(ReadUtil.splitNames(input))
                .isEqualTo(expectedResult);
    }
}

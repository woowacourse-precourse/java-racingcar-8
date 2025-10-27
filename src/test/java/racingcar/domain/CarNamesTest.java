package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ErrorMessage;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class CarNamesTest {

    @Test
    void 이름이_정상적으로_분리된다() {
        CarNames carNames = new CarNames("a,b,c");
        List<String> actualNames = carNames.getNames().stream()
                .map(CarName::getName)
                .toList();
        assertEquals(List.of("a", "b", "c"), actualNames);
    }

    @ParameterizedTest
    @ValueSource(strings = {",", ",,"})
    void 이름이_하나도_없으면_예외가_발생한다(String rawInput) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new CarNames(rawInput);
        });
        assertEquals(ErrorMessage.CAR_LESS_THAN_ONE, exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "a,abcdef", // 1. 길이 초과
            "a,,abc", // 2. 빈 문자열("")
            ",a,abc", // 2. 빈 문자열("")
            "", // 2. 빈 문자열("")
            "a, , abc", // 3. 공백 문자열(" ")
            " " // 3. 공백 문자열(" ")
    })
    void 이름_길이_조건에_맞지_않으면_CarName_생성_시_예외가_발생한다(String rawInput) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new CarNames(rawInput);
        });
        assertEquals(ErrorMessage.CAR_NANE_LENGTH_INVALID, exception.getMessage());
    }
}
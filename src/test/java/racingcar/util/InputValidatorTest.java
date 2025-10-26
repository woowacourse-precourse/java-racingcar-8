package racingcar.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    @DisplayName("이름이 중복됐을 때 예외 테스트")
    void validateDuplicatesTest() {
        List<String> nameCollections = List.of("KIM", "SEOK", "SEOK");
        Assertions.assertThrows(IllegalArgumentException.class, () -> InputValidator.validateCarNames(nameCollections));
    }

    @Test
    @DisplayName("이름의 길이가 5를 넘었을 때 예외 테스트")
    void validateLengthTest() {
        List<String> nameCollections = List.of("KIM", "SEOKREWQ", "SEOK");
        Assertions.assertThrows(IllegalArgumentException.class, () -> InputValidator.validateCarNames(nameCollections));
    }

    @Test
    @DisplayName("클라이언트 입력이 1보다 작으면 안되고 숫자 외엔 입력으로 받을 수 없다")
    void convertToIntTest() {
        String errorMinNumber = "0";
        Assertions.assertThrows(IllegalArgumentException.class, () -> InputValidator.convertToInt(errorMinNumber));
        String errorNumberFormat = "afasfd";
        Assertions.assertThrows(IllegalArgumentException.class, () -> InputValidator.convertToInt(errorNumberFormat));
    }

}
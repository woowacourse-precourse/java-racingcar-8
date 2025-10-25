package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CarNameTest {

    @DisplayName("유효한 자동차 이름 생성 성공")
    @ParameterizedTest
    @ValueSource(strings = {"pobi", "woni", "12345", "a bc"})
    void of(String name) {
        //when
        CarName carName = CarName.of(name);

        //then
        assertEquals(name, carName.toString());
    }

    @DisplayName("양 옆 공백 제거후 이름 생성")
    @ParameterizedTest
    @ValueSource(strings = {" pobi", "woni ", " 12345 ", "     a bc      "})
    void of2(String name) {
        //when
        CarName carName = CarName.of(name);

        //then
        assertEquals(name.trim(), carName.toString());
    }

    @DisplayName("5자 초과로 인한 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"banana", "thisnameislarge", "12345"})
    void of_should_fail(String name) {
        //given
        String userInput = "banana";

        //when
        Executable executable = () ->  CarName.of(userInput);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @DisplayName("Blank 입력으로 인한 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    void of_should_fail2(String name) {

        //when
        Executable executable = () ->  CarName.of(name);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }
}
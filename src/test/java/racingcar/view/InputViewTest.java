package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InputViewTest {

    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;
    private InputStream originalIn;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        originalIn = System.in;
        outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
        Console.close();
    }

    private void setSystemIn(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }


    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
    @MethodSource("provideParticipantNames")
    @DisplayName("자동차 이름들을 입력받아 리스트로 정확히 파싱하는지 테스트")
    void getParticipantsNamesTest(String providedNameInput, List<String> expectedNames) {
        setSystemIn(providedNameInput);
        String expectedPrompt = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

        List<String> actualNames = InputView.getParticipantsNames();

        assertThat(outputStreamCaptor.toString().trim()).isEqualTo(expectedPrompt);
        assertThat(actualNames).isEqualTo(expectedNames);
    }

    static Stream<Arguments> provideParticipantNames() {
        return Stream.of(
            Arguments.of("pobi,woni,jun", List.of("pobi", "woni", "jun")),
            Arguments.of("  alpha, beta , gamma  ", List.of("alpha", "beta", "gamma")), // 공백 제거 테스트
            Arguments.of("single", List.of("single")) // 이름 하나 테스트
        );
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
    @MethodSource("provideRoundNumbers")
    @DisplayName("시도 횟수를 입력받아 숫자로 정확히 변환하는지 테스트")
    void getRoundNumberTest(String input, int expectedNumber) {
        setSystemIn(input);
        String expectedPrompt = "시도할 횟수는 몇 회인가요?";

        Integer actualNumber = InputView.getRoundNumber();

        assertThat(outputStreamCaptor.toString().trim()).isEqualTo(expectedPrompt);
        assertThat(actualNumber).isEqualTo(expectedNumber);
    }

    static Stream<Arguments> provideRoundNumbers() {
        return Stream.of(
            Arguments.of("5", 5),
            Arguments.of(" 10 ", 10), // 공백 포함 숫자 테스트
            Arguments.of("1", 1)
        );
    }

}
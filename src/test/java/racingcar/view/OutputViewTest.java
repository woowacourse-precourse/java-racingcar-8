package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import racingcar.model.Car;

class OutputViewTest {


    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;
    private static final String WINNER_NAME_ANNOUNCE_DIALOGUE = "최종 우승자 : ";
    private static final String RESULT_ANNOUNCE_DIALOGUE = "실행 결과";
    ;


    @BeforeEach
    void setUp() {
        originalOut = System.out;
        outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
    @DisplayName("우승자 레이싱 차 객체를 입력받아 이름만 정확히 추출하는지 테스트")
    @MethodSource("provideWinnerNames")
    void printWinnerAnnouncement(List<String> providedWinnerCar, String expectedWinnerName) {
        String expectedAnnouncementDialogue = WINNER_NAME_ANNOUNCE_DIALOGUE + expectedWinnerName;
        OutputView.printWinnerAnnouncement(providedWinnerCar);
        assertThat(outputStreamCaptor.toString().trim())
            .isEqualTo(expectedAnnouncementDialogue);
    }

    private static Stream<Arguments> provideWinnerNames() {
        return Stream.of(
            Arguments.of(List.of("pobi"), "pobi"),
            Arguments.of(List.of("alpha", "beta"), "alpha, beta")
        );
    }

    @Test
    @DisplayName("레이싱 자동차의 현재 이동 거리가 대시로 출력되는지 테스트")
    void pringCurrentDistanceTest() {
        Car pobi = Car.createCarForTest("pobi", 3);
        Car alpha = Car.createCarForTest("alpha", 5);
        Car beta = Car.createCarForTest("beta", 1);
        List<Car> cars = List.of(pobi, alpha, beta);

        String expectedOutput = String.join(System.lineSeparator(),
            "pobi : ---",
            "alpha : -----",
            "beta : -");

        OutputView.printCurrentDistance(cars);

        assertThat(outputStreamCaptor.toString().trim()).isEqualTo(expectedOutput);

    }

    @Test
    @DisplayName("우승자 알림 안내 문자열 출력 테스트")
    void printResultDialogueTest() {
        OutputView.printResultDialogue();

        assertThat(outputStreamCaptor.toString().trim()).isEqualTo(RESULT_ANNOUNCE_DIALOGUE);
    }

}
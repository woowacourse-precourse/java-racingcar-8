package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


//import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
//import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

//    @Test
//    @DisplayName("자동차 이름을 문자열로 입력받는 함수")
//    void inputCarNamesTest() {
//        //Given
//        InputStream originalIn = System.in;
//        String input = "pobi,woni,jun";
//        System.setIn(new ByteArrayInputStream(input.getBytes()));
//
//        //When
//        Application app = new Application();
//        String result = app.inputCarNames();
//
//        //Then
//        assertThat(result).isEqualTo("pobi,woni,jun");
//        System.setIn(originalIn);
//    }
//
//    @Test
//    @DisplayName("시도 횟수를 문자열로 입력받는 함수")
//    void inputCountTest() {
//        //Given
//        InputStream originalIn = System.in;
//        String input = "2";
//        System.setIn(new ByteArrayInputStream(input.getBytes()));
//
//        //When
//        Application app = new Application();
//        int result = app.inputCount();
//
//        //Then
//        assertThat(result).isEqualTo(2);
//        System.setIn(originalIn);
//    }

    @Test
    @DisplayName("자동자 이름의 문자열을 ','를 통해 배열에 담는 함수")
    void parseCarNamesTest() {
        //Given
        String input = "pobi,woni,jun";

        //When
        Application app = new Application();
        List<String> result = app.parseCarNames(input);

        //Then
        assertThat(result).hasSize(3);
        assertThat(result.get(0)).isEqualTo("pobi");
        assertThat(result.get(1)).isEqualTo("woni");
        assertThat(result.get(2)).isEqualTo("jun");

    }

    @Test
    @DisplayName("자동차 이름 배열을 배열의 길이만큼 순환하여"
            +"배열 내부의 모든 자동차 이름이 5자 이하인 지 검증하는 함수 구현")
    void validateCarNameLengthTestSuccess() {
        //Given
        List<String> carNamesArray = new ArrayList<>();
        carNamesArray.add("pobi");
        carNamesArray.add("woni");
        carNamesArray.add("jun");

        //When & Then
        Application app = new Application();
        assertThatCode(() -> app.validateCarNameLength(carNamesArray))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("ValidateCarNameLength함수 검증 실패")
    void validateCarNameLengthTestFail() {
        //Given
        List<String> carNamesArray = new ArrayList<>();
        carNamesArray.add("jun");
        carNamesArray.add("junhyeong");


        //When  & Then
        Application app = new Application();
        assertThatThrownBy(() -> app.validateCarNameLength(carNamesArray))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하인 이름만 가능합니다.");

    }

    @Test
    @DisplayName("시도 횟수만큼 0-9까지의 값 중 무작위 값을 구하는 함수 구현")
    void generateRandomNumbersTest() {
        //When
        Application app = new Application();
        int randomNumber = app.generateRandomNumbers();

        //Then
        assertThat(randomNumber).isBetween(0, 9);
    }

    @Test
    @DisplayName("GenerateRandomNumbers()에서 여러번 실행 시 범위 내 값만 반환 여부 확인")
    void generateRandomNumbersTestReturnsValueBetween0And9() {
        //When
        Application app = new Application();

        //Then
        for(int i = 0; i < 100; i++) {
            int randomNumber = app.generateRandomNumbers();
            assertThat(randomNumber).isBetween(0, 9);
        }

    }

    @Test
    @DisplayName("자동차 이름 배열을 이용하여 각 자동차마다 이동거리를 딕셔너리 구조로 변환하는 함수 구현")
    void initializeCarPositionsTest() {
        //Given
        List<String> carNamesArray = new ArrayList<>();
        carNamesArray.add("pobi");
        carNamesArray.add("wodi");
        carNamesArray.add("jun");

        //When
        Application app = new Application();
        Map<String, Integer> result = app.initializeCarPositions(carNamesArray);

        //Then
        assertThat(result).hasSize(3);
        assertThat(result).containsKey("pobi");
        assertThat(result).containsKey("wodi");
        assertThat(result).containsKey("jun");
        assertThat(result.get("pobi")).isEqualTo(0);
        assertThat(result.get("wodi")).isEqualTo(0);
        assertThat(result.get("jun")).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차의 위치값을 1씩 증가시키는 함수 구현")
    void moveForwardTest() {
        //Given
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("pobi", 0);
        carPositions.put("wodi", 0);
        carPositions.put("jun", 0);

        //When
        Application app = new Application();
        app.moveForward(carPositions, "pobi");

        //Then
        assertThat(carPositions.get("pobi")).isEqualTo(1);
    }

    @Test
    @DisplayName("무작위 값이 4이상인지 판별하는 함수 구현")
    void isGreaterThanOrEqualFourTestSuccess() {
        //Given
        int randomNumber = 4;

        //When
        Application app = new Application();
        boolean result = app.isGreaterThanOrEqualFour(randomNumber);

        //Then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("IsGreaterThanOrEqualFour()에 대해 4보다 작은 값일 경우")
    void isGreaterThanOrEqualFour_WhenLessThanFour_ReturnsFalse() {
        //Given
        int randomNumber = 3;

        //When
        Application app = new Application();
        boolean result = app.isGreaterThanOrEqualFour(randomNumber);

        //Then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("자동차의 현재 위치를 출력하는 함수 구현")
    void printCarPositionsTest() {
        //Given
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("pobi", 3);
        carPositions.put("wodi", 4);
        carPositions.put("jun", 3);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        //When
        Application app = new Application();
        app.printCarPositions(carPositions);

        //Then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : ---");
        assertThat(output).contains("wodi : ----");
        assertThat(output).contains("jun : ---");
        System.setOut(System.out);
    }

    @Test
    @DisplayName("각 자동차의 위치 값을 비교하여 가장 높은 값을 가진 "
            +"자동차의 이름들을 배열에 담는 함수 구현")
    void findWinnersTest() {
        //Given
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("pobi", 3);
        carPositions.put("wodi", 4);
        carPositions.put("jun", 3);

        //When
        Application app = new Application();
        List<String> result = app.findWinners(carPositions);

        //Then
        assertThat(result).hasSize(1);
        assertThat(result).contains("wodi");
    }

    @Test
    @DisplayName("각 자동차의 위치 값을 비교하여 가장 높은 값을 가진 "
            +"자동차의 이름들을 배열에 담는 함수 구현")
    void findMaxPositionTest() {
        //Given
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("pobi", 3);
        carPositions.put("wodi", 4);
        carPositions.put("jun", 3);

        //When
        Application app = new Application();
        int result = app.findMaxPosition(carPositions);

        //Then
        assertThat(result).isEqualTo(4);
    }

    @Test
    @DisplayName("findWinners()에서 공동 우승자가 존재할 경우")
    void findWinnerMultipleWinnersTest() {
        //Given
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("pobi", 4);
        carPositions.put("wodi", 4);
        carPositions.put("jun", 3);

        //When
        Application app = new Application();
        List<String> result = app.findWinners(carPositions);

        //Then
        assertThat(result).hasSize(2);
        assertThat(result).contains("wodi");
        assertThat(result).contains("pobi");
    }

    @Test
    @DisplayName("승리자 배열을 출력하는 함수 구현")
    void printWinnersTest() {
        //Given
        List<String> winners = new ArrayList<>();
        winners.add("pobi");
        winners.add("wodi");

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        //When
        Application app = new Application();
        app.printWinners(winners);

        //Then
        String output = outputStream.toString();
        assertThat(output).contains("pobi");
        assertThat(output).contains("wodi");
        System.setOut(System.out);
    }

}

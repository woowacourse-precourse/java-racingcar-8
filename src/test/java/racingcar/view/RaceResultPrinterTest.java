package racingcar.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.Car;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RaceResultPrinterTest {

    private RaceResultPrinter raceResultPrinter;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        raceResultPrinter = new RaceResultPrinter();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("\"<자동차명> : -\" 형태로 출력")
    void printRoundResult_CarNameWithDashFormat() {
        // given
        List<Car> cars = Arrays.asList(
            new Car("pobi"),
            new Car("woni")
        );
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : ");
        assertThat(output).contains("woni : ");
    }

    @Test
    @DisplayName("전진한 만큼 \"-\" 문자 표시")
    void printRoundResult_DashCountMatchesPosition() {
        // given
        List<Car> cars = Arrays.asList(new Car("pobi"));
        cars.get(0).move(); // 1칸 전진
        cars.get(0).move(); // 2칸 전진
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : --");
    }

    @Test
    @DisplayName("전진하지 않으면 \"-\" 없이 출력")
    void printRoundResult_NoDashWhenNotMoved() {
        // given
        List<Car> cars = Arrays.asList(new Car("pobi"));
        // move()를 호출하지 않아서 position = 0
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : ");
        assertThat(output).doesNotContain("pobi : -");
    }

    @Test
    @DisplayName("여러 라운드 결과 순차 출력")
    void printRoundResult_MultipleRounds() {
        // given
        List<Car> cars = Arrays.asList(
            new Car("pobi"),
            new Car("woni")
        );
        
        // when
        raceResultPrinter.printRoundResult(cars);
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        String[] lines = output.split("\n");
        assertThat(lines).hasSize(4); // 두 라운드 × 두 자동차 = 4줄 출력
    }

    @Test
    @DisplayName("여러 자동차의 결과 출력")
    void printRoundResult_MultipleCars() {
        // given
        List<Car> cars = Arrays.asList(
            new Car("pobi"),
            new Car("woni"),
            new Car("jun")
        );
        cars.get(0).move(); // pobi 1칸 전진
        cars.get(1).move(); // woni 1칸 전진
        cars.get(1).move(); // woni 2칸 전진
        // jun은 전진하지 않음
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : -");
        assertThat(output).contains("woni : --");
        assertThat(output).contains("jun : ");
    }

    @Test
    @DisplayName("빈 자동차 리스트 출력")
    void printRoundResult_EmptyCarList() {
        // given
        List<Car> emptyCars = Arrays.asList();
        
        // when
        raceResultPrinter.printRoundResult(emptyCars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 5, 10})
    @DisplayName("다양한 전진 거리에 따른 출력")
    void printRoundResult_VariousPositions(int moveCount) {
        // given
        List<Car> cars = Arrays.asList(new Car("test"));
        for (int i = 0; i < moveCount; i++) {
            cars.get(0).move();
        }
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        String expectedDashes = "-".repeat(moveCount);
        assertThat(output).contains("test : " + expectedDashes);
    }

    @Test
    @DisplayName("자동차 이름에 공백이 있는 경우")
    void printRoundResult_CarNameWithSpaces() {
        // given
        List<Car> cars = Arrays.asList(new Car("car with spaces"));
        cars.get(0).move();
        
        // when
        raceResultPrinter.printRoundResult(cars);
        
        // then
        String output = outputStream.toString();
        assertThat(output).contains("car with spaces : -");
    }
}

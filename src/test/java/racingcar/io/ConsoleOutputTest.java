package racingcar.io;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.value.CarName;

class ConsoleOutputTest {

    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("showStart 메서드는 실행 결과 메시지를 출력한다")
    void showStart() {
        // given
        ConsoleOutput output = new ConsoleOutput();

        // when
        output.showStart();

        // then
        String result = outputStream.toString();
        assertThat(result).contains("실행 결과");
    }

    @Test
    @DisplayName("showRound 메서드는 자동차 이름과 위치를 출력한다")
    void showRound() {
        // given
        ConsoleOutput output = new ConsoleOutput();
        Car car1 = new Car(new CarName("pobi"));
        Car car2 = new Car(new CarName("woni"));
        car1.tryMove(4);
        car1.tryMove(5);
        car1.tryMove(6);
        car2.tryMove(4);

        List<Car> entries = List.of(car1, car2);

        // when
        output.showRound(entries);

        // then
        String result = outputStream.toString();
        assertThat(result).contains("pobi : ---");
        assertThat(result).contains("woni : -");
    }

    @Test
    @DisplayName("showRound 메서드는 위치가 0인 경우 대시를 출력하지 않는다")
    void showRoundWithZeroPosition() {
        // given
        ConsoleOutput output = new ConsoleOutput();
        Car car = new Car(new CarName("pobi"));

        List<Car> entries = List.of(car);

        // when
        output.showRound(entries);

        // then
        String result = outputStream.toString();
        assertThat(result).contains("pobi : ");
        assertThat(result).doesNotContain("pobi : -");
    }

    @Test
    @DisplayName("showWinners 메서드는 단독 우승자를 출력한다")
    void showWinners() {
        // given
        ConsoleOutput output = new ConsoleOutput();
        Car winner = new Car(new CarName("pobi"));
        winner.tryMove(4);
        winner.tryMove(5);

        List<Car> winners = List.of(winner);

        // when
        output.showWinners(winners);

        // then
        String result = outputStream.toString();
        assertThat(result).isEqualTo("최종 우승자 : pobi\n");
    }

    @Test
    @DisplayName("showWinners 메서드는 공동 우승자를 쉼표로 구분하여 출력한다")
    void showWinnersWithMultiple() {
        // given
        ConsoleOutput output = new ConsoleOutput();
        Car winner1 = new Car(new CarName("pobi"));
        Car winner2 = new Car(new CarName("woni"));
        Car winner3 = new Car(new CarName("jun"));

        List<Car> winners = List.of(winner1, winner2, winner3);

        // when
        output.showWinners(winners);

        // then
        String result = outputStream.toString();
        assertThat(result).isEqualTo("최종 우승자 : pobi, woni, jun\n");
    }
}
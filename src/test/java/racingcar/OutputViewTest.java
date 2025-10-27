package racingcar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {
    private final OutputView outputView = new OutputView();
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void 실행_결과_시작_메시지_출력() {
        outputView.printResultStart();
        assertThat(output.toString()).contains("실행 결과");
    }

    @Test
    void 라운드_결과_출력() {
        List<Car> cars = new ArrayList<>();
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move();
        car1.move();
        car2.move();
        cars.add(car1);
        cars.add(car2);

        outputView.printRoundResult(cars);
        String result = output.toString();
        assertThat(result).contains("pobi : --");
        assertThat(result).contains("woni : -");
    }

    @Test
    void 우승자_출력() {
        List<String> winners = Arrays.asList("pobi", "jun");
        outputView.printWinners(winners);
        assertThat(output.toString()).contains("최종 우승자 : pobi, jun");
    }
}
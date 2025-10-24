package racingcar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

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
    void 경주_시작_메시지_출력() {
        OutputView outputView = new OutputView();
        outputView.printRacingStart();

        assertThat(outputStream.toString()).contains("실행 결과");
    }

    @Test
    void 자동차_위치_출력() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car1 = new Car("pobi", moveStrategy);
        car1 = car1.move();
        car1 = car1.move();

        Car car2 = new Car("woni", moveStrategy);
        car2 = car2.move();

        OutputView outputView = new OutputView();
        outputView.printRoundResult(List.of(car1, car2));

        String output = outputStream.toString();
        assertThat(output).contains("pobi : --");
        assertThat(output).contains("woni : -");
    }

    @Test
    void 위치가_0인_자동차_출력() {
        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("jun", moveStrategy);

        OutputView outputView = new OutputView();
        outputView.printRoundResult(List.of(car));

        String output = outputStream.toString();
        assertThat(output).contains("jun : ");
    }

    @Test
    void 단독_우승자_출력() {
        OutputView outputView = new OutputView();
        outputView.printWinners(List.of("pobi"));

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi");
    }

    @Test
    void 공동_우승자_출력() {
        OutputView outputView = new OutputView();
        outputView.printWinners(Arrays.asList("pobi", "woni"));

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi, woni");
    }

    @Test
    void 우승자_출력_형식_검증() {
        OutputView outputView = new OutputView();
        outputView.printWinners(Arrays.asList("pobi", "jun"));

        String output = outputStream.toString();
        // 띄어쓰기와 쉼표 형식 정확히 검증
        assertThat(output).contains("최종 우승자 : ");
        assertThat(output).contains("pobi, jun");
    }
}

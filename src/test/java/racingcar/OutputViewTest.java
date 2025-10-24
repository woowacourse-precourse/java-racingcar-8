package racingcar;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    @Test
    void 경주_시작_메시지_출력() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        OutputView outputView = new OutputView();
        outputView.printRacingStart();

        assertThat(outputStream.toString()).contains("실행 결과");
        System.setOut(System.out);
    }

    @Test
    void 자동차_위치_출력() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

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
        System.setOut(System.out);
    }

    @Test
    void 위치가_0인_자동차_출력() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        MoveStrategy moveStrategy = new FixedMoveStrategy(true);
        Car car = new Car("jun", moveStrategy);

        OutputView outputView = new OutputView();
        outputView.printRoundResult(List.of(car));

        String output = outputStream.toString();
        assertThat(output).contains("jun : ");
        System.setOut(System.out);
    }
}

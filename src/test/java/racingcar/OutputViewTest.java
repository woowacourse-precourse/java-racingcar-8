package racingcar;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    @Test
    void 자동차_이름과_이동_거리를_출력한다() {
        // given
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        Car car = new Car("pobi");
        car.move(4);
        car.move(5);

        // when
        OutputView.printCarStatus(car);

        // then
        assertThat(output.toString()).isEqualTo("pobi : --\n");
    }

    @Test
    void 이동_거리가_0이면_대시를_출력하지_않는다() {
        // given
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        Car car = new Car("pobi");

        // when
        OutputView.printCarStatus(car);

        // then
        assertThat(output.toString()).isEqualTo("pobi : \n");
    }

    @Test
    void 라운드_결과를_출력한다() {
        // given
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        cars.get(0).move(4);
        cars.get(1).move(3);

        // when
        OutputView.printRoundResult(cars);

        // then
        assertThat(output.toString()).contains("pobi : -", "woni : ");
    }

    @Test
    void 우승자를_단독으로_출력한다() {
        // given
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        List<String> winners = List.of("pobi");

        // when
        OutputView.printWinners(winners);

        // then
        assertThat(output.toString()).isEqualTo("최종 우승자 : pobi\n");
    }

    @Test
    void 우승자를_공동으로_출력한다() {
        // given
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        List<String> winners = List.of("pobi", "jun");

        // when
        OutputView.printWinners(winners);

        // then
        assertThat(output.toString()).isEqualTo("최종 우승자 : pobi, jun\n");
    }
}


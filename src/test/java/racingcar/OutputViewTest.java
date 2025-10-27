package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class OutputViewTest {
    OutputView outputView = new OutputView();

    @Test
    void formatWinners_formatSingleWinner_whenOnlyOneWinner() {
        List<String> winners = List.of("aaa");
        String result = outputView.formatWinners(winners);
        assertThat(result).isEqualTo("최종 우승자 : aaa");
    }

    @Test
    void formatWinners_formatMultipleWinners_whenMultipleWinner() {
        List<String> winners = List.of("aaa", "bbb", "ccc");
        String result = outputView.formatWinners(winners);
        assertThat(result).isEqualTo("최종 우승자 : aaa, bbb, ccc");
    }

    @Test
    void formatRound_formatCarStatus() {
        Car car1 = new Car("aaa");
        Car car2 = new Car("bbb");
        List<Car> cars = List.of(car1, car2);

        car1.pos = 1;
        car2.pos = 2;

        String car1Output = outputView.formatRound(car1);
        String car2Output = outputView.formatRound(car2);

        assertThat(car1Output).isEqualTo("aaa : -");
        assertThat(car2Output).isEqualTo("bbb : --");
    }


}
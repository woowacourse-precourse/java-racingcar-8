package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("OutputView 출력 형식 테스트")
class OutputViewTest {

    @Test
    @DisplayName("라운드별 출력 포맷 검증")
    void printRoundFormat() {
        Car pobi = new Car("pobi");
        pobi.moveIfCanAdvance(5);

        RacingCars racingCars = new RacingCars(List.of(pobi));
        OutputView view = new OutputView();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        view.printRound(racingCars);

        String printed = out.toString().trim();
        assertThat(printed).contains("pobi : -");
    }
}

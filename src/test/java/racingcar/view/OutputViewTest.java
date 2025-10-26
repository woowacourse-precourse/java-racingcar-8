package racingcar.view;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.Application;
import racingcar.domain.Car;

class OutputViewTest extends NsTest {
    @Test
    void 라운드별_자동차_이름_위치를_출력() {
        OutputView outputView = new OutputView();
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        pobi.move();
        pobi.move();
        jun.move();

        List<Car> cars = Arrays.asList(pobi, woni, jun);

        outputView.printRoundResult(cars);

        assertSimpleTest(() -> {
            assertThat(output()).contains("pobi : --", "woni : ", "jun : -");
        });
    }

    @Test
    void 단독_우승자() {
        OutputView outputView = new OutputView();
        Car pobi = new Car("pobi");
        List<Car> winners = List.of(pobi);

        outputView.printWinners(winners);

        assertSimpleTest(() -> {
            assertThat(output()).contains("최종 우승자 : pobi");
        });
    }

    @Test
    void 공통_우승자() {
        OutputView outputView = new OutputView();
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        List<Car> cars = Arrays.asList(pobi, woni, jun);

        outputView.printWinners(cars);

        assertSimpleTest(() -> {
            assertThat(output()).contains("최종 우승자 : pobi, woni, jun");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}

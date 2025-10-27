package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.presenter.RacingPresenter;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class RacingPresenterTest {

    @Test
    @DisplayName("자동차 진행상황을 문자열로 포맷한다")
    void formatProgress() {
        Car car = new Car("pobi");
        car.move();
        car.move();
        RacingPresenter presenter = new RacingPresenter();
        assertThat(presenter.formatProgressLine(car))
                .isEqualTo("pobi : --");
    }

    @Test
    @DisplayName("우승자 이름을 쉼표로 조인한다")
    void formatWinners() {
        Car a = new Car("pobi");
        Car b = new Car("woni");
        RacingPresenter presenter = new RacingPresenter();
        assertThat(presenter.formatWinnersNames(List.of(a, b)))
                .isEqualTo("pobi, woni");
    }
}
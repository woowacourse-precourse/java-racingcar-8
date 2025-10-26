package racingcar.model;

import org.junit.jupiter.api.Test;
import racingcar.dto.Winners;
import racingcar.exception.CarException;
import racingcar.model.strategy.InplaceNumberGenerator;
import racingcar.model.strategy.MoveNumberGenerator;
import racingcar.model.strategy.RacingRandomNumberGenerator;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    List<String> carNames = List.of("러셀", "베르스타펜", "르끌레르");

    @Test
    void 라운드에서_생성된_랜덤값이_4보다_작다면_모든_자동차는_이동하지_않는다() {
        Cars cars = Cars.of(carNames, new InplaceNumberGenerator());
        cars.runRound();
        assertThat(cars.getCars())
                .allMatch(car -> car.getPosition() == 0);
    }

    @Test
    void 라운드에서_생성된_값이_4보다_크다면_모든_자동차의_전진한다() {
        Cars cars = Cars.of(carNames, new MoveNumberGenerator());
        cars.runRound();
        assertThat(cars.getCars())
                .allMatch(car -> car.getPosition() == 1);
    }

    @Test
    void 공동_우승자가_존재할_수_있다() {
        Cars cars = Cars.of(carNames, new MoveNumberGenerator());
        cars.runRound();
        Winners winners = cars.getWinners();
        assertThat(winners.winnerNames().size()).isEqualTo(carNames.size());
    }

    @Test
    void 모든_자동차가_전진하지_못해도_공동_우승자가_될_수_있다() {
        Cars cars = Cars.of(carNames, new InplaceNumberGenerator());
        cars.runRound();
        Winners winners = cars.getWinners();
        assertThat(winners.winnerNames().size()).isEqualTo(carNames.size());
    }

    @Test
    void 자동차의_이름이_중복되면_예외가_발생해야_한다() {
        carNames = List.of("러셀", "베르스타펜", "르끌레르", "러셀");
        assertThatThrownBy(() -> Cars.of(carNames, new RacingRandomNumberGenerator()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CarException.DUPLICATE_NAME.getErrorMessage());
    }
}

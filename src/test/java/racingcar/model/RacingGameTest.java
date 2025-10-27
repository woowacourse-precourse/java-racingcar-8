package racingcar.model;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.generator.FixedNumberGenerator;
import racingcar.model.rule.MoveRule;
import racingcar.model.rule.RandomMoveRule;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RacingGameTest {

    @Test
    @DisplayName("모든 자동차가 이동하는 게임 진행")
    void startRacingGameWithMove() {
        List<String> carNames = List.of("young", "pobi");
        Cars cars = Cars.fromNames(carNames);

        TrialCount trialCount = new TrialCount("3");
        MoveRule moveRule = new RandomMoveRule(new FixedNumberGenerator(5));

        RacingGame game = new RacingGame(cars, trialCount, moveRule);

        RaceHistory history = game.start();

        List<Cars> raceHistory = history.getRaceHistory();
        assertThat(raceHistory).hasSize(3);
        assertThat(raceHistory.get(0).getCars().get(0).getPosition()).isEqualTo(1);
        assertThat(raceHistory.get(0).getCars().get(1).getPosition()).isEqualTo(1);
        assertThat(raceHistory.get(2).getCars().get(0).getPosition()).isEqualTo(3);
        assertThat(raceHistory.get(2).getCars().get(1).getPosition()).isEqualTo(3);
    }

    @Test
    @DisplayName("단독 우승자 계산")
    void calculateWinner() {
        Car car1 = new Car("young", 5);
        Car car2 = new Car("pobi", 3);
        Car car3 = new Car("jay", 3);
        List<Car> cars = List.of(car1, car2, car3);
        Cars currentState = Cars.fromCars(cars);

        TrialCount trialCount = new TrialCount("1");
        MoveRule moveRule = new RandomMoveRule(new FixedNumberGenerator(5));

        RacingGame game = new RacingGame(currentState, trialCount, moveRule);

        game.start();
        List<Car> winners = game.getWinners().getCars();

        assertThat(winners).hasSize(1);
        assertThat(winners).extracting(Car::getName)
                .containsExactlyInAnyOrder("young");
    }

    @Test
    @DisplayName("공동 우승자 계산")
    void calculateWinners() {
        Car car1 = new Car("young", 3);
        Car car2 = new Car("pobi", 5);
        Car car3 = new Car("jay", 5);
        List<Car> cars = List.of(car1, car2, car3);
        Cars currentState = Cars.fromCars(cars);

        TrialCount trialCount = new TrialCount("1");
        MoveRule moveRule = new RandomMoveRule(new FixedNumberGenerator(0));

        RacingGame game = new RacingGame(currentState, trialCount, moveRule);

        game.start();
        List<Car> winners = game.getWinners().getCars();

        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "jay");
    }
}

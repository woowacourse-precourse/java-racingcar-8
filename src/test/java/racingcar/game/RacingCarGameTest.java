package racingcar.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.game.RacingCarGame;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

class RacingCarGameTest {

    private final RacingCarGame racingCarGame = new RacingCarGame();

    @DisplayName("자동차 객체가 생성되어 리스트에 저장된다.")
    @Test
    void car_instance_in_list_success() {
        // given
        String readData = "car1,car2,car3";

        // when
        racingCarGame.createCar(readData);

        // then
        assertThat(racingCarGame.getCars())
                .hasSize(3)
                .extracting("name", "moveCount")
                .contains(
                        tuple("car1", 0),
                        tuple("car2", 0),
                        tuple("car3", 0)
                );
    }

    @DisplayName("랜덤 숫자가 4 이상이면 moveCount가 1 증가 한다.")
    @Test
    void random_number_4_or_higher_moveCount_plus_one() {
        // given
        String readData = "car1,car2";
        racingCarGame.createCar(readData);

        // when
        racingCarGame.randomMove(9, 9);
        racingCarGame.randomMove(9, 9);
        List<Car> cars = racingCarGame.randomMove(9, 9);

        // then
        assertThat(cars)
                .extracting("name", "moveCount")
                .contains(
                        tuple("car1", 3),
                        tuple("car2", 3)
                );
    }

    @DisplayName("우승자 리스트 반환 한다.")
    @Test
    void winner_list_return() {
        // given
        String readData = "car1,car2";
        racingCarGame.createCar(readData);
        racingCarGame.randomMove(9, 9);
        racingCarGame.randomMove(9, 9);
        racingCarGame.randomMove(9, 9);

        // when
        List<Car> winnerList = racingCarGame.getWinnerList();

        // then
        assertThat(winnerList)
                .extracting("name", "moveCount")
                .contains(
                        tuple("car1", 3),
                        tuple("car2", 3)
                );
    }
}
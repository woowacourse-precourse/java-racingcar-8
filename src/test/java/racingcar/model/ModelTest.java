package racingcar.model;


import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ModelTest {
    @Test
    @DisplayName("4 이상일 때 앞으로 전진 테스트")
    void moveTest() {
        Car testCar = new Car("testCar");
        testCar.move(4);
        Assertions.assertThat(testCar.getForwardCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("가장 많이 전진한 차량이 우승한다.")
    void finalWinnerNameReturnTest_SingleWinner() {
        List<String> nameCollections = List.of("A", "B");
        RacingGame racingGame = new RacingGame(nameCollections);

        List<Car> carList = racingGame.getCarList();
        carList.get(0).move(4);
        carList.get(1).move(3);

        List<String> finalWinnerName = racingGame.finalWinnerNameReturn();
        Assertions.assertThat(finalWinnerName).containsExactly("A");
    }

    @Test
    @DisplayName("공동 우승자가 발생할 경우 모두 반환한다.")
    void finalWinnerNameReturnTest_MultipleWinners() {
        List<String> nameCollections = List.of("A", "B");
        RacingGame racingGame = new RacingGame(nameCollections);

        List<Car> carList = racingGame.getCarList();
        carList.get(0).move(4);
        carList.get(1).move(4);

        List<String> finalWinnerName = racingGame.finalWinnerNameReturn();
        Assertions.assertThat(finalWinnerName).containsExactly("A", "B");
    }


}
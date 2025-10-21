package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ResultFormatterTest {

  @Test
  @DisplayName("Car 의 상태를 문자열로 잘 Formatter 하는지 테스트")
  void currentState() {
    Car carA = new Car("Hong", 3);
    Car carB = new Car("Dong", 2);

    ResultFormatter resultFormatter = new ResultFormatter();
    String carFormatterA = resultFormatter.currentState(carA);
    String carFormatterB = resultFormatter.currentState(carB);

    Assertions.assertThat(carFormatterA).isEqualTo("Hong : ---");
    Assertions.assertThat(carFormatterB).isEqualTo("Dong : --");
  }

  @Test
  @DisplayName("Car 객체 중 가장 큰 forwardCount 를 반환")
  void maxCountCar() {
    List<Car> carList = List.of(new Car("Hong", 3), new Car("Dong", 2));

    ResultFormatter resultFormatter = new ResultFormatter();
    Assertions.assertThat(resultFormatter.maxCountCar(carList)).isEqualTo(3);
  }

  @Test
  @DisplayName("CarList에서 forwardCount 이 가장 큰 car 객체들의 이름을 반환")
  void finalWinnerNameReturn() {
    List<Car> carList = List.of(new Car("Hong", 3),
        new Car("Dong", 2),
        new Car("K8", 3));

    ResultFormatter resultFormatter = new ResultFormatter();
    List<String> finalWinnerNames = resultFormatter.finalWinnerNameReturn(carList);

    Assertions.assertThat(finalWinnerNames).containsExactly("Hong", "K8");
  }

  @Test
  @DisplayName("최종 우승자 포멧터 적용한 출력 테스트")
  void getFinalWinner(){
    List<Car> carList = List.of(new Car("Hong", 3),
        new Car("Dong", 2),
        new Car("K8", 3));

    ResultFormatter resultFormatter =  new ResultFormatter();
    String finalWinner = resultFormatter.getFinalWinner(carList);

    Assertions.assertThat(finalWinner).isEqualTo("최종 우승자 : Hong, K8");
  }
}
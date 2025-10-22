package racingcar;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.util.InputValidator;
import racingcar.view.InputSplitter;
import racingcar.view.ResultFormatter;

public class RacingCarTest {

  @Test
  @DisplayName("통합 테스트")
  void racingCarTest() {
    String input = "K3, K7, K8";
    int tryCnt = 2;

    InputSplitter inputSplitter = new InputSplitter();
    List<String> carNames = inputSplitter.readCarNames(input);

    InputValidator inputValidator = new InputValidator();
    inputValidator.validateCarNames(carNames);

    List<Car> carList = new ArrayList<>();
    for (int i = 0; i < carNames.size(); i++) {
      carList.add(new Car(carNames.get(i)));
    }

    //모의 시뮬레이션 (랜덤값을 줄 수 없어서 자체 테스트)
    carList.get(0).run(5); //k3 -
    carList.get(1).run(2); //k7
    carList.get(2).run(6); //k8 -

    carList.get(0).run(5); //k3 --
    carList.get(1).run(4); //k7 -
    carList.get(2).run(6); //k8 --

    ResultFormatter resultFormatter = new ResultFormatter();
    Assertions.assertThat(resultFormatter.currentState(carList.get(0))).isEqualTo("K3 : --");
    Assertions.assertThat(resultFormatter.currentState(carList.get(1))).isEqualTo("K7 : -");
    Assertions.assertThat(resultFormatter.currentState(carList.get(2))).isEqualTo("K8 : --");

    String finalWinner = resultFormatter.getFinalWinner(carList);
    Assertions.assertThat(finalWinner).isEqualTo("최종 우승자 : K3, K8");

  }
}

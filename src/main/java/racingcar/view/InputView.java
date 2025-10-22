package racingcar.view;
import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.common.CarNameSplitter;
import racingcar.validation.CarNameValidator;

public class InputView {
  private final CarNameSplitter carNameSplitter;
  private final CarNameValidator carNameValidator;

  public InputView() {
    this.carNameSplitter = new CarNameSplitter();
    this.carNameValidator = new CarNameValidator();
  }

  public List<String> inputCarNames() {
    System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    String input = Console.readLine();

    // 이름 분리
    List<String> carNames = carNameSplitter.split(input);

    // 이름 검증
    carNameValidator.validateAll(carNames);

    return carNames;
  }
}

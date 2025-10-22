//package racingcar.controller;
//
//import camp.nextstep.edu.missionutils.Console;
//import camp.nextstep.edu.missionutils.Randoms;
//import java.util.ArrayList;
//import java.util.List;
//import racingcar.model.Car;
//import racingcar.util.InputValidator;
//import racingcar.view.InputView;
//import racingcar.view.ResultFormatter;
//
//public class RacingCar {
//
//  static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
//  static final String PROMPT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";
//  private final InputView inputView;
//  private final InputValidator inputValidator;
//  private final ResultFormatter resultFormatter;
//
//  public RacingCar(InputView inputView, InputValidator inputValidator,
//      ResultFormatter resultFormatter) {
//    this.inputView = inputView;
//    this.inputValidator = inputValidator;
//    this.resultFormatter = resultFormatter;
//  }
//
//  public void execute() {
//    System.out.println(PROMPT_CAR_NAMES);
//    String input = Console.readLine();
//    System.out.println(PROMPT_TRY_COUNT);
//    int tryCnt = inputValidator.convertToInt(Console.readLine());
//
//    List<String> carNames = inputView.readCarNames(input);
//    inputValidator.validateCarNames(carNames);
//
//    List<Car> carList = new ArrayList<>();
//    for (String name : carNames) {
//      carList.add(new Car(name));
//    }
//
//    while (tryCnt-- > 0) {
//      StringBuilder sb = new StringBuilder();
//      for (Car car : carList) {
//        int randomInt = Randoms.pickNumberInRange(0, 9);
//        car.run(randomInt);
//        sb.append(resultFormatter.currentState(car)).append("\n");
//      }
//      System.out.println(sb.toString());
//    }
//    System.out.println(resultFormatter.getFinalWinner(carList));
//  }
//}

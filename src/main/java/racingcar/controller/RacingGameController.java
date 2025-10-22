package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
  private final InputView inputView;
  private final OutputView outputView;

  public RacingGameController() {
    this.inputView = new InputView();
    this.outputView = new OutputView();
  }

  public void run() {
    // 자동차 이름 입력
    List<String> carNames = inputView.inputCarNames();

    // 시도 횟수 입력
    int tryNum = inputView.inputTryNum();

    // 게임 생성
    RacingGame racingGame =  new RacingGame(carNames);

    // 경주 진행 및 결과 출력
    System.out.println("실행 결과");
    for(int i = 0; i < tryNum; i++){
      racingGame.race();
      outputView.printRace(racingGame.getCars());
    }

    // 우승자 확인
    List<Car> winners = racingGame.findWinners();
    outputView.printWinners(winners);
  }
}

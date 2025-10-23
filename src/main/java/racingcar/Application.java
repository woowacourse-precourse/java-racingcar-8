package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.controller.RacingController;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        /*
        TODO
             테스트 코드 작성
             OutputView가 여기저기서 사용됨, 유틸 클래스로 만들었으니 충분히 괜찮은가
         */
        String carNames = InputView.carNames();
        String totalTurn = InputView.totalTurn();
        RacingRequest request =  new RacingRequest(totalTurn, carNames);

        RacingController racingController = RacingController.requestOf(request);

        RacingResponse response = racingController.processRacing();

        OutputView.winner(response);

        Console.close();
    }
}

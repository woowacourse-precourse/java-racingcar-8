package racingcar.controller;

import racingcar.service.RacingcarService;
import racingcar.view.InputView;
import racingcar.view.ResultView;

public class RacingcarController {
    private final InputView inputView = new InputView();
    private final ResultView resultView = new ResultView();
    private final RacingcarService racingcarService = new RacingcarService();

    /**
     * main()에서 호출
     * View 및 덧셈 로직 호출
     */
    public void run() {
        try {
            String names = inputView.getName();
            int count = Integer.parseInt(inputView.getCount());
            // 서비스 기능 불러오기
            resultView.printResult();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

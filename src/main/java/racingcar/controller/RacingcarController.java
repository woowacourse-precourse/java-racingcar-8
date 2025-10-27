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
     * View 및 주행 로직 호출
     */
    public void run() {
        try {
            String names = inputView.getName();
            int count = Integer.parseInt(inputView.getCount());
            resultView.printResult(racingcarService.getResult(names, count));
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

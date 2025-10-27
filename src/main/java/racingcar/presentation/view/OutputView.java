package racingcar.presentation.view;

import java.util.List;
import racingcar.model.GameResult;
import racingcar.model.RacingCar;
import racingcar.model.SnapShot;
import racingcar.utils.StringUtils;

public class OutputView {

    private static final String RESULT_TITLE = "실행 결과";
    private static final String POSITION_MAKER = "-";

    private static final String WINDER_MESSAGE_PREFIX = "최종 우승자 :";
    private static final String WINNER_DELIMITER = ",";

    private OutputView() {
    }

    public static void renderResult(GameResult gameResult) {
        System.out.println(RESULT_TITLE);
        renderSnapShots(gameResult.getSnapShots());
        renderWinner(gameResult.winer());
    }

    private static void renderWinner(List<RacingCar> winer) {
        List<String> names = winer.stream().map(RacingCar::getName).toList();
        System.out.printf(WINDER_MESSAGE_PREFIX + " %s", String.join(WINNER_DELIMITER, names));

    }

    private static void renderSnapShots(List<SnapShot> snapShots) {
        for (SnapShot snapShot : snapShots) {
            renderSnapShot(snapShot);
            System.out.println();
        }
    }

    private static void renderSnapShot(SnapShot snapShot) {
        for (RacingCar racingCar : snapShot.racingCars()) {
            System.out.printf("%s : %s\n", racingCar.getName(),
                    StringUtils.repeat(POSITION_MAKER, racingCar.getPosition()));
        }
    }
}

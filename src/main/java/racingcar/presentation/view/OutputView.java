package racingcar.presentation.view;

import java.util.List;
import racingcar.racinggame.GameResult;
import racingcar.racinggame.RacingCar;
import racingcar.racinggame.SnapShot;
import racingcar.utils.StringUtils;

public class OutputView {

    private static final String RESULT_TITLE = "실행 결과";
    private static final String POSITION_MAKER = "-";

    private OutputView() {
    }

    public static void renderResult(GameResult gameResult) {
        System.out.println(RESULT_TITLE);
        renderSnapShots(gameResult.getSnapShots());
        renderWinner(gameResult.winer());
    }

    private static void renderWinner(List<RacingCar> winer) {
        List<String> names = winer.stream().map(RacingCar::getName).toList();
        System.out.printf("최종 우승자 : %s",String.join(",",names));

    }

    private static void renderSnapShots(List<SnapShot> snapShots) {
        for (SnapShot snapShot : snapShots) {
            renderSnapShot(snapShot);
            System.out.println();
        }
    }

    private static void renderSnapShot(SnapShot snapShot) {
        for (RacingCar racingCar : snapShot.getRacingCars()) {
            System.out.printf("%s : %s\n", racingCar.getName(),
                    StringUtils.repeat(POSITION_MAKER, racingCar.getPosition()));
        }
    }
}

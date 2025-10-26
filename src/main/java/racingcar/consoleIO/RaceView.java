package racingcar.consoleIO;

import racingcar.car.CarScoreInfo;

import java.util.List;

public class RaceView {
    private final static String RACE_VIEW_DELIMITER="-";
    private final static String FINAL_WINNER = "최종 우승자 : ";
    private final static String FINAL_WINNER_DELIMITER = ",";
    private final static String MIDDLE_RACING_DELIMITER = " : ";
    private final static String RACE_PROCESS_ANNOUNCEMENT = "실행 결과";

    public static void showRaceProcessing() {
        System.out.println(RACE_PROCESS_ANNOUNCEMENT);
    }

    public static void showWinner(List<String> winners){
        System.out.println(FINAL_WINNER + String.join(FINAL_WINNER_DELIMITER, winners));
    }

    public static void showRacing (List<CarScoreInfo> carsCarScoreInfoDTOS) {
        for(CarScoreInfo nowCarScore : carsCarScoreInfoDTOS) {
            String nowCarRacingView = makeRacingView(nowCarScore);
            System.out.println(nowCarScore.name()+MIDDLE_RACING_DELIMITER+nowCarRacingView);
        }
        System.out.println();
    }

    private static String makeRacingView (CarScoreInfo nowCarScore) {
        StringBuilder nowCarRacingView = new StringBuilder();
        int nowScore = nowCarScore.score();

        while (nowScore-->0) {
            nowCarRacingView.append(RACE_VIEW_DELIMITER);
        }

        return nowCarRacingView.toString();
    }

}

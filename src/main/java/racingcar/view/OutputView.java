package racingcar.view;

import racingcar.domain.RacingCar;

import java.util.List;

/**
 * 출력을 담당하는 뷰 클래스
 */
public final class OutputView {

    private static final String OUTPUT_GUIDE_PROMPT = "\n실행 결과";
    private static final String RACING_CAR_POSITION_MARKER = "-";
    private static final String RACING_CAR_DELIMITER = " : ";
    private static final String WINNER_INTRO_PROMPT = "최종 우승자 : ";
    private static final String WINNER_SEPARATOR = ", ";

    public void printOutputGuidePrompt() {
        System.out.println(OUTPUT_GUIDE_PROMPT);
    }

    public void printRacingCars(List<RacingCar> racingCars) {
        StringBuilder message = new StringBuilder();

        for (RacingCar racingCar : racingCars) {
            message.append(formatRacingCar(racingCar)).append("\n");
        }

        System.out.println(message);
    }

    private String formatRacingCar(RacingCar racingCar) {
        return racingCar.getName() + RACING_CAR_DELIMITER + RACING_CAR_POSITION_MARKER.repeat(racingCar.getPosition());
    }

    public void printWinners(List<String> winners) {
        System.out.println(WINNER_INTRO_PROMPT + String.join(WINNER_SEPARATOR, winners));
    }
}

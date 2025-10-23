package racingcar.view;

import racingcar.domain.RacingCar;

import java.util.List;

/**
 * 출력을 담당하는 유틸리티 클래스
 */
public class OutputView {

    /**
     * 객체 생성 및 상속 방지
     */
    private OutputView() {
        throw new AssertionError();
    }

    public static void printOutputGuidePrompt() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRacingCars(List<RacingCar> racingCars) {
        racingCars.forEach(c -> System.out.println(c.getRacingCarInfo()));
        System.out.println();
    }

    public static void printWinners(List<RacingCar> racingCars) {
        int max = getMaxPosition(racingCars);
        List<String> winners = getWinners(racingCars, max);
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private static int getMaxPosition(List<RacingCar> racingCars) {
        int max = 0;
        for (RacingCar racingCar : racingCars) {
            max = Math.max(max, racingCar.getPosition());
        }
        return max;
    }

    private static List<String> getWinners(List<RacingCar> racingCars, int maxPosition) {
        return racingCars.stream()
                .filter(c -> c.getPosition() == maxPosition)
                .map(RacingCar::getName)
                .toList();
    }
}

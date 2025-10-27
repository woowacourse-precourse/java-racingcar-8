package racingcar;

import java.util.List;

public class OutputView {
    /**
     * 실행 결과 시작 메시지를 출력한다.
     */
    public void printResultStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    /**
     * 각 라운드 결과를 출력한다.
     *
     * @param cars 자동차 목록
     */
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + createPositionBar(car.getPosition()));
        }
        System.out.println();
    }

    /**
     * 자동차의 위치를 "-"로 표시한 문자열을 생성한다.
     *
     * @param position 자동차의 위치
     * @return 위치를 나타내는 문자열
     */
    private String createPositionBar(int position) {
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < position; i++) {
            bar.append("-");
        }
        return bar.toString();
    }

    /**
     * 최종 우승자를 출력한다.
     *
     * @param winners 우승자 목록
     */
    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

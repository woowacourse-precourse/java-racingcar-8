package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    /**
     * "실행 결과" 헤더 출력
     * GameController가 게임 시작 전에 호출
     */
    public void printExecutionResultHeader() {
        System.out.println("실행 결과");
    }

    /**
     * 현재 라운드의 실행 결과를 출력 (ex. "pobi : --")
     * @param cars 현재 Car 객체 리스트
     */
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String name = car.getName();
            // car.getPosition() (int) 값을 "-" 문자열로 변환
            String position = convertPositionToHyphens(car.getPosition());

            System.out.printf("%s : %s\n", name, position);
        }
        System.out.println();
    }

    /**
     * position (int) 값을 하이픈(-) 문자열로 변환 (ex. 3 -> "---")
     * @param position 자동차의 현재 위치
     * @return 하이픈 문자열
     */
    private String convertPositionToHyphens(int position) {
        return "-".repeat(position);
    }

    /**
     * 최종 우승자 리스트를 받아 포맷에 맞게 출력 (ex. "최종 우승자 : pobi, jun")
     * @param winners 우승자 이름 리스트
     */
    public void printWinners(List<String> winners) {
        String joinedNames = String.join(", " + winners);

        System.out.println("최종 우승자 : " + joinedNames);
    }
}

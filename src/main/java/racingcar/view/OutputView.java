package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {

    public void showRacingResultTitle() {
        System.out.println("\n실행 결과");
    }

    public void showRacingResult(List<Car> carList) {
        carList.forEach(car -> {
            String name = car.getName();
            Integer forwardCount = car.getForwardCount();
            System.out.println(name + " : " + convertCountToDash(forwardCount));
        });

        // 출력 양식 맞추기
        System.out.println();
    }

    public void showRacingWinner(List<String> winnerList) {
        String winners = String.join(", ", winnerList);
        System.out.println("최종 우승자 : " + winners);
    }

    private String convertCountToDash(Integer forwardCount) {
        return "-".repeat(forwardCount);
    }
}

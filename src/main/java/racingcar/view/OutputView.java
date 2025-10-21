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
            int forwardCount = car.getForwardCount();
            System.out.println(name + " : " + convertCountToDash(forwardCount));
        });

        // 출력 양식 맞추기
        System.out.println();
    }

    private String convertCountToDash(Integer forwardCount) {
        return "-".repeat(forwardCount);
    }
}

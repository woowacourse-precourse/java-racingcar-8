package racingcar.view;

import racingcar.domain.Cars;

public class OutputView {
    public OutputView() {
    }


    public void showCurrent(Cars cars) {
        System.out.println("실행 결과");
        cars.printCurrent();
        System.out.println();
    }
}

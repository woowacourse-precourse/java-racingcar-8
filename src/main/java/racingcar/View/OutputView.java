package racingcar.View;

import racingcar.Model.Car;

import java.util.List;

public class OutputView {

    // 차수별 실행 결과.
    public void printResultByOrder(List<Car> carList){
        for (Car car : carList){
            System.out.print(car.getName() + " : ");
            for (int i=0; i<car.getScore(); i++){
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void printResult(){

        System.out.println("\n" + "실행 결과");

    }

}

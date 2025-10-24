package racingcar.View;

import racingcar.Model.Car;
import racingcar.Model.Cars;
import racingcar.Model.RaceResult;

import java.util.List;

public class OutputView {

    // 차수별 실행 결과.
    public void printResultByOrder(List<Car> carList){

        for (Car car : carList){
            System.out.print(car.getName() + " : ");
            printBar(car);
            System.out.println();
        }
        System.out.println();

    }

    public void printResult(RaceResult raceResult){

        System.out.print("최종 우승자 : ");

        String result = String.join(", ", raceResult.getWinnerList());
        System.out.println(result);

    }

    public void printBar(Car car){

        for (int i=0; i<car.getScore(); i++){
            System.out.print("-");
        }

    }

}

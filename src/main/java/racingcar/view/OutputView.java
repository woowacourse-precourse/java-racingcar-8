package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    public void printHead(){
        System.out.println("\n실행결과");
    }

    public void printResult(List<Car> cars){
        for(Car car : cars){
            System.out.print(car.getName()+" : ");
            printPosition(car);
        }
        System.out.println();
    }

    private void printPosition(Car car){
        for(int i=0; i<car.getPosition(); i++){
            System.out.print("-");
        }
        System.out.println();
    }

    public void printWinners(List<String> winners){
        System.out.print("최종 우승자 : ");

        for(int i=0; i<winners.size(); i++){
            System.out.print(winners.get(i));
            if(i<winners.size()-1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}

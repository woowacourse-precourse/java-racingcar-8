package racingcar;

import java.util.*;

public class OutputView {

    public void printText(){
        System.out.println("실행 결과");
    }

    public void printRound(Cars cars){
        for(Car car : cars.getCars()){
            System.out.println(car.getName() + " : " + toDistance(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners){
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private String toDistance(int position){
        String result = "";
        for(int i=0; i<position; i++){
            result += "-";
        }
        return result;
    }
}

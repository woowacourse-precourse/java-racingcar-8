package view;

import domain.Car;

import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class View {

    public static void carNameInputView(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void roundInputView(){
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void winnerOutputView(List<Car> winners){
        String names = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + names);
    }
}

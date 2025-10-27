package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {

    public void printResult(){
        System.out.println("\n실행 결과");
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getDistance()));
        }
        System.out.println();
    }

    public void printWinners(List<Car> list){
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");

        for(int i = 0; i < list.size() - 1; i++) {
            sb.append(list.get(i).getName() + ", ");
        }
        sb.append(list.getLast().getName());
        System.out.print(sb);
    }
}

package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;

import java.util.List;

public class OutputView {
    private OutputView() {}

    public static void printStart() {
        System.out.println("실행 결과");
    }
    
    //회차별 자동차 상태 출력
    public static void printRaceStatus(Cars cars) {
        List<Car> carList = cars.getCars();
        for (Car car : carList) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println(); // 회차 사이 빈 줄
    }

    public static void printWinners(List<Car> winners) {
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");

        for (int i = 0; i < winners.size(); i++) {
            sb.append(winners.get(i).getName());
            if (i < winners.size() - 1) {
                sb.append(", ");
            }
        }

        System.out.println(sb.toString());
    }
    

}

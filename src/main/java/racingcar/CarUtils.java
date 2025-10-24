package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class CarUtils {
    int max;

    CarUtils() {
        this.max = 0;
    }

    public void raceCars(List<Car> cars) {
        for (Car car : cars) {
            int num = Randoms.pickNumberInRange(0, 9);
            System.out.println(car.race(num));
            this.max = Math.max(max, car.distance);
        }
    }

    public void printRace(int round, List<Car> cars) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < round; i++) {
            raceCars(cars);
            System.out.println("\n");
        }
    }

    public void printWinner(List<Car> cars) {
        List<String> winners = new ArrayList<>();
        for(Car car : cars){
            addIsWinner(winners,car);
        }
        String printWinner = makeWinnerText("최종 우승자 : ", String.join(",",winners));
        System.out.println(printWinner);
    }

    private String makeWinnerText(String prefix, String content){
        return prefix + content;
    }

    private void addIsWinner(List<String> winners, Car car) {
        if(car.distance == this.max){
            winners.add(car.name);
        }
    }
}

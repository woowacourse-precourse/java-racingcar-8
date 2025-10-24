package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static List<Car> makeCarList(String nameSeq){
        String[] names = nameSeq.split(",");
        return makeCars(names);
    }

    private static List<Car> makeCars(String[] names){
        List<Car> cars = new ArrayList<>();
        for(String name : names){
            cars.add(new Car(name));
        }
        return cars;
    }

    public static void raceCars(List<Car> cars){
        for(Car car : cars) {
            int num = Randoms.pickNumberInRange(0,9);
            System.out.println(car.race(num));
        }
    }

    public static void printCars(int round, List<Car> cars){
        System.out.println("실행 결과");
        for(int i = 0; i < round; i++) {
            Utils.raceCars(cars);
            System.out.println("\n");
        }
    }
}

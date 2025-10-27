package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.model.Car;
import racingcar.model.CarName;
import racingcar.model.CarPosition;
//import camp.nextstep.edu.missionutils. Randoms.pickNumberInRange(0, 9);

public class Application {
    public static void main(String[] args) {
//        String userInput = Console.readLine();
        try {
            Car car = new Car("asdf");
            car.moveForward(45);
            System.out.println(car.getName() + car.getPosition());
        } catch (Exception e) {
            System.out.println("Error -> " + e.getMessage());
        }
    }
}


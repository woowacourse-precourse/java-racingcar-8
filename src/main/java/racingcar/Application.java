package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {

        StringParser stringParser = new StringParser();
        ArrayList<String> carName;
        CarFactory carFactory = new CarFactory();
        ArrayList<Car> cars;


        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String str = Console.readLine();

        carName = stringParser.parseCars(str);

        cars = carFactory.make(carName);





    }
}

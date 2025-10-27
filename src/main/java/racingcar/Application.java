package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String cars = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요? ");
        String input = Console.readLine();
        if (input.isEmpty()) {
            throw new IllegalArgumentException();
        }
        int times = Integer.parseInt(input);
        if(times <= 0){
            throw new IllegalArgumentException();
        }

        List<Car> carList = new ArrayList<>();
        String[] carName = cars.split(",");
        for(String name: carName){
            name = name.trim();
            if (name.length() > 5 || name.isEmpty()){
                throw new IllegalArgumentException();
            }

            carList.add(new Car(name));
        }

        Game game = new Game(carList);
        game.start(times);
        game.end();
    }
}
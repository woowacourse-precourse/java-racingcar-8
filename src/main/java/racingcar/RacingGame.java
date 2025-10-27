package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars = new ArrayList<>();

    public RacingGame(String input){
        String[] names = input.split(",");
        for (String name : names){
            cars.add(new Car(name));
        }
    }
    public void startRace(int tryCount){
        for (int i = 0; i < tryCount; i++){
            for (Car car : cars){
                int randomNumber = Randoms.pickNumberInRange(0,9);
                car.move(randomNumber);
            }
            printRoundResult();
        }
    }

    public void printRoundResult(){
        //각 라운드마다 결과 출력
        for (Car car: cars){
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(){
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<String> winners = new ArrayList<>();
        for (Car car: cars){
            if (car.getPosition() == maxPosition){
                winners.add(car.getName());
            }
        }

        System.out.println("최종 우승자 : " + String.join(",", winners));

    }

}

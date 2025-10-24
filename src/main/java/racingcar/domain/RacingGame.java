package racingcar.domain;

import java.util.List;
import java.util.ArrayList;
import racingcar.util.RandomNumberGenerator;
public class RacingGame {

    private List<Car> cars;
    private int attempts;

    public RacingGame(List<String> carNames, int attempts) {
        this.cars = new ArrayList<>();
        for(String carName : carNames){
            cars.add(new Car(carName));
        }
        this.attempts = attempts;
    }

    public void playRound() {
        for(Car car : cars){
            if(RandomNumberGenerator.shouldMove()){
                car.move();
            }
        }
    }
    public void playGame() {
        for(int i = 0; i < attempts; i++){
            playRound();
        }
    }
    
    public void printResult() {
        System.out.println("실행 결과");
        for(int i = 0; i < attempts; i++){
            for(Car car : cars){
                System.out.println(car.getName() + " : " + car.getPositionString());
            }
            System.out.println();
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getAttempts() {
        return attempts;
    }
}

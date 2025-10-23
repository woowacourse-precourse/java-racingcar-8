package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RacingLogic {
    private static final int MOVE_AVAILABLE = 4;

    public void run(String carNames, int rounds){
        List<Car> cars = parseCars(carNames);

        System.out.println("\n실행 결과");
        for (int r = 0; r < rounds; r++){
            playOneRound(cars);
            printSnapShot(cars);
            System.out.println();
        }

        List<String> winners = findWinners(cars);
        System.out.println("최종 우승자 : " + String.join(", ", winners));

    }


    List<Car> parseCars(String raw) {
        String[] parts = raw.split(",");
        List<Car> cars = new ArrayList<>();

        for(String p : parts) {
            String name = p.trim();
            if(!name.isEmpty()){
                cars.add(new Car(name));
            }
        }
        if(cars.isEmpty()){
            throw new IllegalArgumentException("차는 1개 이상 필요합니다.");
        }
        return cars;
    }

    int random0to9() {
        return ThreadLocalRandom.current().nextInt(10); // 0 ~ 9
    }

    void playOneRound(List<Car> cars) {
        for (Car car: cars) {
            int n = random0to9();
            if (n >= MOVE_AVAILABLE){
                car.move();
            }
        }
    }

    void printSnapShot(List<Car> cars){
        for (Car car: cars){
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
    }

    List<String> findWinners(List<Car> cars){
        int max = 0;

        for (Car c : cars){
            max = Math.max(max, c.getPosition());
        }

        List<String> winners = new ArrayList<>();

        for(Car c : cars){
            if(c.getPosition() == max){
                winners.add(c.getName());
            }
        }
        return winners;
    }

}

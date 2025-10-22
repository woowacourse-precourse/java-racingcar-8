package racingcar;

import java.util.List;

public class RacingGame {

    public void run() {
        String cars = Input.inputCars();
        String times = Input.inputTimes();

        List<Pair<String, Integer>> carsArray = Parsing.parseCars(cars);
        int t = Parsing.parseTimes(times);

        for (int i = 0; i < t; i++) {
            playRound(carsArray);
            Output.printRoundResult(carsArray);
        }


    }

    void playRound(List<Pair<String, Integer>> cars) {
        for(int i = 0; i < cars.size(); i++) {
            int randomNumber = Random.getRandomNumber(0, 9);
            if(randomNumber >= 4) Car.go(cars.get(i));
        }
    }
}

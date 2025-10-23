package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    public void run() {
        String cars = Input.inputCars();
        List<Pair<String, Integer>> carsArray = Parsing.parseCars(cars);
        String times = Input.inputTimes();
        int t = Parsing.parseTimes(times);

        for (int i = 0; i < t; i++) {
            playRound(carsArray);
            Output.printRoundResult(carsArray);
        }

        List<String> winners = determineWinners(carsArray);
        Output.printWinners(winners);

    }

    void playRound(List<Pair<String, Integer>> cars) {
        for (int i = 0; i < cars.size(); i++) {
            int randomNumber = Random.getRandomNumber(0, 9);
            if (randomNumber >= 4) {
                Car.go(cars.get(i));
            }
        }
    }

    List<String> determineWinners(List<Pair<String, Integer>> cars) {
        List<String> winners = new ArrayList<>();
        Integer maxval = 0;

        for (int i = 0; i < cars.size(); i++) {
            if (maxval < cars.get(i).second) {
                maxval = cars.get(i).second;
            }
        }

        for (int i = 0; i < cars.size(); i++) {
            if (maxval == cars.get(i).second) {
                winners.add(cars.get(i).first);
            }
        }

        return winners;
    }


}

package racingcar;

import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RacingCarGame {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    public void run(){
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();
        String carInput = inputView.readCarNames();

        String[] carsName = inputParser.parseCarNames(carInput);

        Car[] cars = toCars(carsName);

        String attemptsInput = inputView.readAttempts();
        Attempts attempts = Attempts.of(attemptsInput);

        runRounds(attempts, cars, outputView);

        // 2.4 우승자 판단
        printWinners(cars, outputView);
    }

    private static void printWinners(Car[] cars, OutputView outputView) {
        int max=0;
        for (Car car : cars) {
            max = Math.max(car.getLocation(),max);
        }

        ArrayList<String> winnerList = new ArrayList<>();
        for (Car car : cars) {
            if(car.getLocation()==max){
                winnerList.add(car.getName());
            }
        }

        String winners =  "최종 우승자 : " +String.join(",",winnerList);

        outputView.printWinners(winners);
    }

    private static void runRounds(Attempts attempts, Car[] cars, OutputView outputView) {
        for(int i = 0; i < attempts.toInt(); i++){
            playRound(cars);
            printRound(cars, outputView);
        }
    }

    private static void printRound(Car[] cars, OutputView outputView) {
        outputView.printRoundHeader();
        for (Car car : cars) {
            outputView.printCarStatus(car.getName(), car.getLocation());
        }
        System.out.println();
    }

    private static void playRound(Car[] cars) {
        for(Car car : cars){
            int randomNumber =pickNumberInRange(RANDOM_MIN,RANDOM_MAX);
            if(randomNumber>=MOVE_THRESHOLD){
                car.forward();
            }
        }
    }


    private Car[] toCars(String[] carsName) {
        Car[] cars = new Car[carsName.length];
        for (int i = 0; i < carsName.length; i++) {
            cars[i] = new Car(carsName[i]);
        }
        return cars;
    }
}

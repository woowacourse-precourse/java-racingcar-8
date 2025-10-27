package racingcar.Controller;

import racingcar.Model.*;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();

    private final RandomMove randomMove = new RandomMove();
    private final MovePolicy movePolicy = new MovePolicy();

    private RaceResult raceResult;

    private Cars cars;
    private TrialNumber trialNumber;

    public RacingController(InputView inputView){
        this.inputView = inputView;
    }

    public void getInfo(){
        inputView.getInput();

        List<String> nameList = inputView.getNameOfCars();
        cars = new Cars(nameList);
        String numberOfTrials = inputView.getNumberOfTrials();
        trialNumber = new TrialNumber(numberOfTrials);

    }

    public void startRace(){

        List<Car> carList = cars.getCarList();

        System.out.println("\n" + "실행 결과");
        for (int i=0; i< trialNumber.getNumberOfTrials(); i++){
            race(carList);
            outputView.printResultByOrder(carList);
        }

        raceResult = new RaceResult(cars);

        outputView.printResult(raceResult);

    }

    private void race(List<Car> carList){
        for (Car car : carList){
            move(car);
        }
    }

    private void move(Car car){
        int randomNumber = randomMove.pickNumber();
        if (movePolicy.move(randomNumber)){
            car.increaseScore();
        }
    }

}

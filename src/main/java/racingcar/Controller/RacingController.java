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

    public RacingController(InputView inputView){
        this.inputView = inputView;
    }

    public void getInfo(){
        inputView.getInput();
        cars = new Cars(inputView);
    }

    public void startRace(){

        if (cars.isThereOnlyOneCar()){
            throw new IllegalArgumentException("출전 자동차가 2대 이상이어야 경주가 가능합니다.");
        }

        List<Car> carList = cars.getCarList();

        System.out.println("\n" + "실행 결과");
        for (int i=0; i< inputView.getNumberOfTrials(); i++){
            race(carList);
            outputView.printResultByOrder(carList);
        }

        raceResult = new RaceResult(inputView);
        raceResult.setWinner(cars);

        outputView.printResult(raceResult);

    }

    private void race(List<Car> carList){
        for (Car car : carList){
            int randomNumber = randomMove.pickNumber();
            if (movePolicy.move(randomNumber)){
                car.increaseScore();
            }
        }
    }

}

package racingcar.Controller;

import racingcar.Model.Car;
import racingcar.Model.Cars;
import racingcar.Model.MovePolicy;
import racingcar.Model.RandomMove;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    private final RandomMove randomMove = new RandomMove();
    private final MovePolicy movePolicy = new MovePolicy();

    private Cars cars;

    public RacingController(InputView inputView, OutputView outputView){
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void getInfo(){
        inputView.getInput();
        cars = new Cars(inputView);
    }

    public void startRace(){

        List<Car> carList = cars.getCarList();

        for (int i=0; i< inputView.getNumberOfTrials(); i++){
            for (Car car : carList){
                int randomNumber = randomMove.pickNumber();
                if (movePolicy.move(randomNumber)){
                    car.addScore();
                }
            }

            outputView.printResultByOrder(carList);

        }

    }

}

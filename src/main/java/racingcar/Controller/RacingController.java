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

    private RandomMove randomMove = new RandomMove();
    private MovePolicy movePolicy = new MovePolicy();

    private Cars cars;
    private List<Car> carList;

    public RacingController(InputView inputView, OutputView outputView){
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void getInfo(){
        inputView.getInput();
        cars = new Cars(inputView);
    }

    public void startRace(){

        carList = cars.getCarList();

        for (int i=0; i< inputView.getNumberOfTrials(); i++){
            for (Car car : carList){
                int randomNumber = randomMove.pickNumber();
                if (movePolicy.move(randomNumber)){
                    car.addScore();
                }
            }

            // 차수별 실행 결과 출력
            for (Car car : carList){
                System.out.println(car.getName() + ": " + car.getScore());
            }

        }

    }

}

package racingcar;

public class RaceController {

    private Cars cars;
    private RandomNumber randomNumber;
    private MoveRule moveRule;
    private OutputView outputView;

    public RaceController(Cars cars, RandomNumber randomNumber, MoveRule moveRule, OutputView outputView){
        this.cars = cars;
        this.randomNumber = randomNumber;
        this.moveRule = moveRule;
        this.outputView = outputView;
    }

    public void run(int conut){
        outputView.printText();
        for(int i=0; i<conut; i++){
            cars.move(randomNumber, moveRule);
            outputView.printRound(cars);
        }
        outputView.printWinners(cars.getWinners());
    }
}

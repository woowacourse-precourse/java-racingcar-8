package racingcar;

public class RaceController {

    private Cars cars;
    private RandomNumber randomNumber;
    private MoveRule moveRule;

    public RaceController(Cars cars, RandomNumber randomNumber, MoveRule moveRule){
        this.cars = cars;
        this.randomNumber = randomNumber;
        this.moveRule = moveRule;
    }

    public void run(int conut){
        for(int i=0; i<conut; i++){
            cars.move(randomNumber, moveRule);
        }
    }
}

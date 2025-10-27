package racingcar;

public class Application {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        RaceController raceController = new RaceController(carFactory);
        raceController.race();
    }
}

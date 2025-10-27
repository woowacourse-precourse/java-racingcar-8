package racingcar;


import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        List<Car> cars = Input.readCars();
        int attempts = Input.readAttempts();
        Game game = new Game(cars, new RandomMove());
        game.run(attempts);
    }
}

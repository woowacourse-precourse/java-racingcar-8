package racingcar.domain;

public class Car {

    private String name;

    private int moveCount;

    private boolean winner;

    public String getName() {
        return this.name;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public boolean getWinner() {
        return winner;
    }

    public void plusMoveCount(){
        moveCount += 1;
    }

    public Car(String name) {
        this.name = name;
        this.moveCount = 0;
        this.winner = false;
    }

    public static CarDto carDto(Car car){
        return new CarDto(car.getName(), car.getMoveCount(), car.getWinner());
    }
}



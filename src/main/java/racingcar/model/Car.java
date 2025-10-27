package racingcar.model;

public class Car {
    int position = 0;
    private int carNumber;
    private String carName;

    public Car() {
        this.position = 0;
    }

    public Car(int carNumber, String carName) {
        this.carNumber = carNumber;
        this.carName = carName;
    }

    public int getRandom() {
        double randomValue = Math.random();
        return (int) (randomValue * 9);
    }

    public boolean getStatus() {
        return getRandom() > 3;
    }

    public void tryMove() {
        if(getStatus()) {
            this.position++;
        }
    }

    public int getPosition() {
        return position;
    }


    public String getCarName() {
        return carName;
    }

    public int getCarNumber() {
        return carNumber;
    }

}

package racingcar.model;

public class RacingCar {

    private String carName;

    private int winNumber = 0;

    public RacingCar(String carName){
        this.carName = carName;
    }

    public String getName(){
        return this.carName;
    }

    public void addWinNumber(){
        winNumber++;
    }

    public int getWinNumber(){
        return winNumber;
    }
}

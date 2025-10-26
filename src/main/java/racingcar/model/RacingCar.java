package racingcar.model;

public class RacingCar {
    private static final int MOVE_CONDITION = 4;
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private final String carName;
    private int position;

    private RacingCar(String carName){
        validateCarName(carName);
        this.carName = carName;
        position = 0;
    }

    public static RacingCar from(String carName){
        return new RacingCar(carName);
    }

    public void move(int randomNumber){
        if(randomNumber >= MOVE_CONDITION){
            position++;
        }
    }

    private void validateCarName(String carName){
        if(carName.length() > MAX_CAR_NAME_LENGTH){
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public String getCarName(){
        return carName;
    }

    public int getPosition(){
        return position;
    }
}

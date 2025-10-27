package racingcar.Domain;

public class RacingCar {
    private String racingCarName;
    private int carPosition = 0;

    public RacingCar(String racingCarName) {
        this.racingCarName = racingCarName;
    }

    public String getRacingCarName() {
        return racingCarName;
    }

    public void setRacingCarName(String racingCarName) {
        this.racingCarName = racingCarName;
    }

    public int getCarPosition() {
        return carPosition;
    }

    public void increaseCarPosition() {  //carPosition은 setter 사용 없이 해당 메소드를 통해 차의 위치만 이동
        carPosition++;
    }
}

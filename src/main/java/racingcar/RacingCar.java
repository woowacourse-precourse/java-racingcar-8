package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RacingCar {
    private String name;
    private int cnt;
    private int dice;
    public RacingCar(String name) {
        this.name = name;
        this.cnt = 0;
        this.dice = 0;
    }
    public String getName() {
        return name;
    }
    public void move() {
        if(this.dice>=4){
            this.cnt++;
        }
    }
    public int getCnt() {
        return cnt;
    }

    public int getDice() {
        return dice;
    }

    public void setDice() {
        this.dice = pickNumberInRange(0,9);
    }
}

package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private String name;
    private int position;
    private int randomNumber;

    public Car(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getMovePosition() {
        return position;
    }

    private void movePosition() {
        this.position += 1;
    }

    private void createRandomNumber(){
        this.randomNumber =  Randoms.pickNumberInRange(0,9);
        ImpossibleMove();
    }

    private void ImpossibleMove(){
        if(this.randomNumber >= 4){
            movePosition();
        }
    }
}

package racingcar.Model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private String name = "";
    private int randomNumber = 0;

    public Car(String name){

        this.name = name;
        this.randomNumber = Randoms.pickNumberInRange(0, 9);

    }

    public void introduce(){

        System.out.println("my name is " + name);

    }

}

package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    //name of the racing car
    private final String name;
    //distance the car travelled
    private int distance;

    //Constructor - sets car name
    Car(String name){
        this.name = name;
    }

    public void move(){
        //rand must be gte 4
        int rand = Randoms.pickNumberInRange(0, 9);

        if(rand >= 4) {
            this.distance += 1;
        }
    }

    public String getName(){
        return name;
    }

    public int getDistance(){
        return distance;
    }

    public void printDistance(){
        for(int i = 0; i < distance; i++){
            System.out.print("-");
        }
    }
}

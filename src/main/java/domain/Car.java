package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private String name;
    private int length;

    public Car(String carName){
        this.name = carName;
        this.length = 0;
    }

    public void forward(MoveStartegy moveStartegy){
        if(moveStartegy.movable()){
            this.length++;
        }
    }

    public String getName(){
        return this.name;
    }

    public int getPosition(){
        return this.length;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<this.length;i++){
            sb.append("-");
        }
        return this.name+" : "+sb;
    }
}

package racingcar.Model;

public class Car {

    private String name = "";
    private int score = 0;

    public Car(String name){
        this.name = name;
    }

    public void increaseScore(){
        this.score++;
    }

    public String getName(){
        return this.name;
    }

    public int getScore(){
        return this.score;
    }

}

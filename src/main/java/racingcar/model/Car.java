package racingcar.model;

public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private final String name;
    private int moves;

    public Car(String name){
        this.name = name;
        this.moves = 0;
    }

    public void move(int randomNumber){
        if(randomNumber >= MOVE_THRESHOLD){
            this.moves++;
        }
    }

    public String getName(){
        return this.name;
    }

    public int getMoves(){
        return this.moves;
    }
}

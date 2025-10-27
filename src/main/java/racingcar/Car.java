package racingcar;

import java.util.ArrayList;

public class Car implements Comparable<Car> {
    private String name;
    private int numOfProceed;
    private ArrayList<Boolean> history;

    // constructor
    public Car(String carName) {
        name = carName;
        numOfProceed = 0;
        history = new ArrayList<>();
    }

    public Car(String carName, ArrayList<Boolean> gameHistory) {
        name = carName;
        numOfProceed = 0;
        history = gameHistory;
    }

    // getter
    public ArrayList<Boolean> getHistory() {
        return history;
    }

    public int getNumOfProceed() {
        return numOfProceed;
    }

    public String getName() {
        return name;
    }

    // setter
    public void setNumOfProceed(int newVal) {
        numOfProceed = newVal;
    }

    public void setHistory(ArrayList<Boolean> newList) {
        history = newList;
    }

    @Override
    public int compareTo(Car c) {
        return (numOfProceed > c.numOfProceed) ? 1 : -1;
    }
}

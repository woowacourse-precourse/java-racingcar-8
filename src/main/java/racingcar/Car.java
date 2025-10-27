package racingcar;

import java.util.ArrayList;

/**
 * 자동차 경주에 나오는 자동차의 정보를 저장하는 역할입니다.
 */
public class Car implements Comparable<Car> {
    private String name;
    private int numOfProceed;
    private ArrayList<Boolean> history;

    // constructor

    // 이름만으로
    public Car(String carName) {
        name = carName;
        numOfProceed = 0;
        history = new ArrayList<>();
    }

    // 따로 기록이 있을 경우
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

    // for Collections.max(), 다른 compareTo와 다르게 같은 경우 0을 반환하지 않음
    @Override
    public int compareTo(Car c) {
        return (numOfProceed > c.numOfProceed) ? 1 : -1;
    }
}

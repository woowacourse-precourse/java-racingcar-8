package racingcar.domain;

import racingcar.common.RacingCarConstants;

import java.util.ArrayList;
import java.util.List;

public class Car {
    private String carName;
    private int position=0;
    private int status=0;
    private List<Integer> records = new ArrayList<>();

    public Car(String carName) {
        this.carName=carName;
    }

    public String getCarName() {
        return carName;
    }

    public int getPosition() {
        return position;
    }

    public void setStatus(int status) {
        this.status=status;
    }

    public int getRecords(int i) {
        return records.get(i);
    }

    public int getRecordSize(){
        return records.size();
    }

    public void addRecord() {
        this.records.add(position);
    }

    public void run() {
        if(status>= RacingCarConstants.RUN_CONDITION){
            this.position+= RacingCarConstants.RUN_STEP;
        }
    }
}

package racingcar.model;

import racingcar.util.Config;
import racingcar.util.ExceptionMessages;

public class Car {
    private final String name;
    private int moveNumber = 0;

    public Car(String name) {
        checkNullName(name);
        checkEmptyName(name);
        checkMaximumNameLength(name);
        this.name = name;
    }

    public void moveForward(int number){
        boolean conditionSatisfied = checkMoveCondition(number);
        if (conditionSatisfied){
            this.moveNumber += 1;
        }
    }

    private boolean checkMoveCondition(int number){
        return number >= Config.CAR_MOVE_CONDITION.get();
    }

    private void checkMaximumNameLength(String name){
        if(name.length() > Config.MAXIMUM_NAME_LENGTH.get()){
            throw new IllegalArgumentException(ExceptionMessages.CAR_NAME_LONGER_THAN_MAXIMUM.get());
        }
    }

    private void checkEmptyName(String name){
        if(name.trim().isEmpty()){
            throw new IllegalArgumentException(ExceptionMessages.CAR_NAME_EMPTY.get());
        }
    }

    private void checkNullName(String name){
        if(name==null){
            throw new IllegalArgumentException(ExceptionMessages.CAR_NAME_NULL.get());
        }
    }

    public int getMoveNumber() {
        return moveNumber;
    }

    public String getName() {
        return name;
    }
}

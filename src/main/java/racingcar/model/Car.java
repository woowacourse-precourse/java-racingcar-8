package racingcar.model;

import racingcar.util.Config;
import racingcar.util.ExceptionMessages;

public class Car {
    private final String name;

    public Car(String name) {
        checkNullName(name);
        checkEmptyName(name);
        checkMaximumNameLength(name);
        this.name = name;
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

}

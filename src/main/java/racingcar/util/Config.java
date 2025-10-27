package racingcar.util;

public enum Config {

    MAXIMUM_NAME_LENGTH(5),
    MINIMUM_RACE_NUMBER(1),
    ;

    private final int value;

    Config(int value){
        this.value = value;
    }

    public int get(){
        return value;
    }
}

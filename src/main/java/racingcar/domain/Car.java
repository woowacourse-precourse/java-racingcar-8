package racingcar.domain;

import racingcar.exception.Validator;

public class Car {
    private String carName;
    private Integer position;

    private Car(String name){
        Validator.validateCarName(name);
        this.carName = name;
        this.position = 0;
    }

    public static Car buildCar(String name){
        return new Car(name);
    }

    // 현재 위치 갱신
    public void updatePosition(Integer number){
        if (number >= 4){
            position += 1;
        }
    }

    // 현재 위치 반환
    public Integer getCarPosition(){
        return position;
    }

    // 자동차 이름 반환
    public String getCarName(){
        return carName;
    }

}

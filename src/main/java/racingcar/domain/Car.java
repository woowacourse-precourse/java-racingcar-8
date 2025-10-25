package racingcar.domain;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;
    private static final int DISTANCE = 1;

    private String name;
    private int position = 0;

    private Car(String name){
        validate(name);
        this.name = name;
    }

    // 정적 팩토리 메서드
    public static Car createCar(String name){
        return new Car(name);
    }

    // 자동차 스스로의 인스턴스 변수를 검증하여 응집도를 높임
    private void validate(String name){
        if(name==null || name.isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if(name.length()>MAX_NAME_LENGTH){
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    // 움직일 거리를 스스로 알고있기 때문에 매개변수를 받지 않음
    public void move(){
        this.position+=DISTANCE;
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }

}

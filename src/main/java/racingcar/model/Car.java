package racingcar.model;

public class Car {

    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 5;
    private static final String NAME_VALIDATION_ERROR_MESSAGE = "[ERROR] 자동차 이름은 1자 이상 5자 이하만 가능합니다.";

    private final String name;
    private int position;

    public Car(String name){
        validateName(name.trim());  // 입력시 공백 가능
        this.name = name.trim();
        this.position = 0;
    }

    private void validateName(String name){
        // 이름이 비어있거나(공백만 있는 경우 포함) 5자를 초과하면 예외
        if (name.isEmpty() || name.length() > MAX_NAME_LENGTH){
            throw new IllegalArgumentException(NAME_VALIDATION_ERROR_MESSAGE);
        }
    }

    /*
     * MoveStrategy의 결정에 따라 자동차를 1칸 전진시킵니다.
     * moveStrategy 이동 여부를 결정할 전략 객체
     */
    public void move(MoveStrategy moveStrategy){
        if (moveStrategy.isMovable()){
            this.position++;
        }
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }
}

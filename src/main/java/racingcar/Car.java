package racingcar;

public class Car {
    private int location;
    private final String name;

    public Car(String name) {
        validateCarName(name);
        this.name = name;
        this.location=0;
    }

    public void forward(){
        this.location++;
    }
    

    public int getLocation(){
        return this.location;
    }

    public String getName() {
        return name;
    }

    private void validateCarName(String name){
        if(name.length()>5){
            throw new IllegalArgumentException("이름이 5글자 초과 되었습니다");
        }
    }
}

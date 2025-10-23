package racingcar;

public class Car {
    private final String name;
    private int position = 0;


    public Car(String name){
        String n = name == null ? " " : name.trim();
        // 위에 식을 풀어쓰면 다음과 같음.
//        if (name == null) {
//            n = "";
//        } else {
//            n = name.trim();
//        }
        if(n.isEmpty()){
            throw new IllegalArgumentException("빈 이름은 허용하지 않습니다.");
        }

        if(n.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다. 현재 입력 : [ " + n + " ]");
        }

        this.name = n;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        position++;
    }


}

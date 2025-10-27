package racingcar;

public class Car {

    private final String name;
    private int position = 0;

    // 기본 생성자 -> private 으로 new 생성 막아둠
    private Car(String name) {
        this.name = name;
    }

    // 정적 팩토리 메소드
    public static Car getInstance(String name){
        validateName(name);
        return new Car(name.trim());
    }

    // 자동차 이름 검증 메소드
    public static void validateName(String name){

        if(name.isBlank()) throw new IllegalArgumentException("자동차 이름은 꼭 적어주세요!!");
        if(name.length() > 5) throw new IllegalArgumentException("자동차 이름은 5자를 넘을 수 없습니다!!");
    }

    // 자동차 전진 메소드
    // 랜덤으로 생성된 숫자가 4 이상인지 검증 -> 전진 또는 멈춤
    public void move(RandomStrategy randomStrategy){
        if(randomStrategy.validationMove()){
            position++;
        }
    }

    // ===== get 메소드 =====
    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }
}

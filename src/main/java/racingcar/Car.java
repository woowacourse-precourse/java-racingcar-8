package racingcar;


public class Car {
    private static final int NAME_MAX_LEN = 5;
    
    private final String name;
    private int position = 0;

    private Car(String name){
        validateName(name);
        this.name = name;
    }

    public static Car of(String name){
        return new Car(name);
    }

    public void move(){
        position += 1;
    }

    public int position(){
        return position;
    }

    public String name(){
        return name;
    }

    public String render(){
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" : ");
        sb.append("-".repeat(Math.max(0,position)));
        return sb.toString();
    }

    private void validateName(String name){
        if(name == null){
            throw new IllegalArgumentException("[에러] 이름이 null입니다.");
        }
        String trimmed = name.trim();

        if(trimmed.isEmpty()){
            throw new IllegalArgumentException("[에러] 빈이름은 허용되지 않습니다.");
        }

        if(trimmed.length() > NAME_MAX_LEN){
            throw new IllegalArgumentException("[에러] 자동차 이름은 5자 이하여야 합니다." + trimmed);
        }

        if (trimmed.contains(" ")) {
            // 선택: 과제에서 공백 금지 명시X지만 흔한 실수 방지용
            throw new IllegalArgumentException("[ERROR] 이름에 공백을 포함할 수 없습니다: " + trimmed);
        }
    }
}

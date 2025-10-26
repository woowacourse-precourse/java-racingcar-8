package racingcar.model;

public class AttemptCount {
    private final int value;

    private AttemptCount(int value) {this.value = value ;}

    public static AttemptCount from(String raw){
        if(raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("이동 횟수는 1 이상의 정수여야 합니다.");
        }
        final int parsed;
        try {
            parsed = Integer.parseInt(raw.trim());
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("이동 횟수는 1 이상의 정수여야 합니다.");
        }
        if (parsed < 1){
            throw new IllegalArgumentException("이동 횟수는 1 이상의 정수여야 합니다.");
        }
        return new AttemptCount(parsed);

    }
    public int value() {return value;}
}

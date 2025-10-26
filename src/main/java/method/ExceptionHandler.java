package method;

public class ExceptionHandler {
    
    public ExceptionHandler() {
    }
    
    public void checkString(String carName) {
        for (int i = 0; i < carName.length(); i++) {
            if (('a' <= carName.charAt(i) && carName.charAt(i) <= 'z')
                    || 'A' <= carName.charAt(i) && carName.charAt(i) <= 'Z') continue;
            else throw new IllegalArgumentException("자동차 이름은 문자만 입력 가능합니다.");
        }
        
        if (carName.length() > 5)
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
    }
    
    public void checkNumber(String tryCountString) {
        for (int i = 0; i < tryCountString.length(); i++) {
            if ('0' <= tryCountString.charAt(i) && tryCountString.charAt(i) <= '9') continue;
            else throw new IllegalArgumentException("횟수는 숫자만 입력 가능합니다.");
        }
    }
}

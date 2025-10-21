package racingcar.interfaces.adapter.oubound;

public enum ErrorMessages {
    NAME_LENGTH_ERROR("[ERROR] 이름 길이가 6이상 입니다 %s");
    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }
    public String formatObject(Object... objects) {
        return message.formatted(objects);
    }
}

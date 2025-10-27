package racingcar.dto;

public record RoundResponse(String name, Integer score) {
    private static final String FORWARD = "-";

    public String getResponse() {
        String forward = FORWARD.repeat(score);
        return String.format("%s : %s", name, forward);
    }
}

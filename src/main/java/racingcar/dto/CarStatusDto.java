package racingcar.dto;

public record CarStatusDto(String name, int position) {
    private static final String NAME_POSITION_DELIMITER = " : ";
    private static final String POSITION_MARKER = "-";

    @Override
    public String toString() {
        return name + NAME_POSITION_DELIMITER + POSITION_MARKER.repeat(position);
    }
}

package racingcar.domain;


public class FixedLengthTrack implements Track {
    // Constants

    // Fields
    private final int length;

    // Public constructor
    public FixedLengthTrack(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("트랙 길이는 1 이상이어야 합니다.");
        }
        this.length = length;
    }

    // Public methods
    @Override
    public int getLength() {
        return length;
    }
}

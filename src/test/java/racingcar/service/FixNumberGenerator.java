package racingcar.service;

/**
 * 테스트용 고정값 생성기
 */
public class FixNumberGenerator implements NumberGenerator{
    private final int fixNumber;

    public FixNumberGenerator(int fixNumber) {
        this.fixNumber = fixNumber;
    }


    @Override
    public int generate() {
        return fixNumber;
    }
}

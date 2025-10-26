package racingcar;

public class FixedNumber implements NumberPick{
    private final int[] seq;
    private int idx = 0;

    public FixedNumber(int... seq) {
        this.seq = seq;
    }

    @Override
    public int next() {
        int v = seq[idx % seq.length];
        idx++;
        return v;
    }
}

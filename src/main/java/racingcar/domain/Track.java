package racingcar.domain;

public interface Track {
    // Constants

    // Fields
    public int getLength();
    public TrackProgress normalizeProgress(int distance);

    // Inner types
    public final class TrackProgress {
        // Constants

        // Fields
        private final int lapGain;
        private final int normalizedDistance;

        // Public constructor
        public TrackProgress(int lapGain, int normalizedDistance) {
            this.lapGain = lapGain;
            this.normalizedDistance = normalizedDistance;
        }

        // Public methods
        public int getLapGain() {
            return lapGain;
        }

        public int getNormalizedDistance() {
            return normalizedDistance;
        }
    }
}

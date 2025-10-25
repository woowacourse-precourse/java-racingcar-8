package racingcar.util;

public class Parser {

    public long parseTrialCount(String trialCount) {
        long parsedTrialCount;
        try {
            parsedTrialCount = Long.parseLong(trialCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수로는 양의 정수만 입력할 수 있습니다.");
        }
        return parsedTrialCount;
    }
}

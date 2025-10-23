package racingcar;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.Assertions;

import java.util.List;

public class WriterAssertions extends AbstractAssert<WriterAssertions, MockCliWriter> {

    protected WriterAssertions(MockCliWriter actual) {
        super(actual, WriterAssertions.class);
    }

    public static WriterAssertions assertThat(MockCliWriter actual) {
        return new WriterAssertions(actual);
    }

    public WriterAssertions printedRaceResult(List<String> expectedWinNames) {
        isNotNull();
        Assertions.assertThat(actual.printRaceResultCalled).isTrue();
        Assertions.assertThat(actual.winnerNames).isEqualTo(expectedWinNames);
        return this;
    }

    public WriterAssertions printRaceProgressCalledTimes(int expectedTimesOfCall) {
        isNotNull();
        Assertions.assertThat(actual.printRaceProgressCalledTimes).isEqualTo(expectedTimesOfCall);
        return this;
    }
}

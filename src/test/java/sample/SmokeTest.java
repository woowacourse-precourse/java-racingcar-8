package sample;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class SmokeTest {
    @Test
    void assertj와_junit_연동_확인() {
        assertThat(1 + 1).isEqualTo(2);
    }
}

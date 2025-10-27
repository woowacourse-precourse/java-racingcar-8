package racingcar.model.vo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

record Attempt(int attemptNumber) {
   public Attempt{
       if (attemptNumber <= 0) {
           throw new IllegalArgumentException("실행 횟수는 1이상의 양수를 입력해야 합니다");
       }
   }
}

public class AttemptTest {
    @Test
    void 숫자_저장_성공_테스트() {
        int attemptNumber = 15;
        Attempt attempt = new Attempt(attemptNumber);

        assertThat(attempt.attemptNumber()).isEqualTo(attemptNumber);
    }
}

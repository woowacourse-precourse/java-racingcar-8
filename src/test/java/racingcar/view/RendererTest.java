package racingcar.view;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarSnapshot;

class RendererTest {
    @Test
    void 하이픈_렌더링_T010() {
        String line = Renderer.line(new CarSnapshot("pobi", 4));
        assertThat(line).isEqualTo("pobi : ----");
    }
}
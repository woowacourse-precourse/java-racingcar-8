package racingcar.view;

import racingcar.domain.CarSnapshot;

public final class Renderer {
    private Renderer() {}
    public static String line(CarSnapshot s) {
        return s.name() + " : " + "-".repeat(s.position());
    }
}
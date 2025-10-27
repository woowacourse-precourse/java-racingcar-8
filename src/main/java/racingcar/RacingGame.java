package racingcar;

import java.util.stream.IntStream;
import racingcar.io.RacingCarReader;
import racingcar.io.RacingCarWriter;
import racingcar.model.Cars;

/**
 * 레이싱 게임 클래스
 */
public class RacingGame {
    private final RacingCarReader reader;
    private final RacingCarWriter writer;

    public RacingGame(RacingCarReader racingCarReader, RacingCarWriter racingCarWriter) {
        this.reader = racingCarReader;
        this.writer = racingCarWriter;
    }

    /**
     * 레이싱 게임을 시작하는 함수
     */
    public void racingGameRun() {
        // 입력
        reader.read();
        Cars cars = new Cars(reader.getCarList());
        int tryCount = reader.getTryCount();

        //로직
        writer.startOutput();
        IntStream.range(0, tryCount).forEach(i -> {
            cars.move();
            writer.currentResults(cars.getList());
        });

        //출력
        writer.winnerWrite(cars.getList());
    }
}

package racingcar.client;

import racingcar.client.converter.Converter;
import racingcar.dto.RacingCars;
import racingcar.dto.SetupInput;
import racingcar.io.IOHandler;

public class RacingCarView {

    private final IOHandler ioHandler;
    private final Converter<RacingCars, String> converter;

    public RacingCarView(IOHandler ioHandler, Converter converter) {
        this.ioHandler = ioHandler;
        this.converter = converter;
    }

    public SetupInput reqeustSetupInput() {
        String carNames = ioHandler.getCarNames();
        RacingCars racingCar = converter.convert(carNames);

        int tryCount = ioHandler.getTryCount();

        return SetupInput.create(tryCount, racingCar);
    }


}

package racingcar.server;

import racingcar.common.CommonConfig;
import racingcar.common.RouterName;
import racingcar.common.ServerRouter;
import racingcar.server.port.in.PlayHandler;
import racingcar.server.port.in.SaveHandler;
import racingcar.server.port.in.WinnerHandler;
import racingcar.server.port.out.CarRepository;
import racingcar.server.port.out.GeneratorNumber;
import racingcar.server.port.out.MemoryCarRepository;
import racingcar.server.port.out.RandomGeneratorNumber;
import racingcar.server.service.CarService;
import racingcar.server.service.PlayService;

public class ServerConfig {
    private CarRepository getRepository() {
        return new MemoryCarRepository();
    }
    private CarService getService() {
        return new CarService(getRepository());
    }
    private GeneratorNumber getGeneratorNumber() {
        return new RandomGeneratorNumber();
    }
    private PlayService getPlayService() {
        return new PlayService(getService(),getGeneratorNumber());
    }
    public void addRouter(CommonConfig commonConfig) {
        ServerRouter serverRouter = commonConfig.getServerRouter();
        serverRouter.addRoute(RouterName.SAVE,(request)->new SaveHandler(getService()).saveCarNames(request));
        serverRouter.addRoute(RouterName.PLAY,(request)->new PlayHandler(getService(),getPlayService()).getCars());
        serverRouter.addRoute(RouterName.WINNER, (request) -> new WinnerHandler(getService()).getWinners());
    }
}

package racingcar.server;

import racingcar.common.CommonConfig;
import racingcar.common.RouterName;
import racingcar.common.ServerRouter;
import racingcar.server.port.in.SaveHandler;
import racingcar.server.port.out.CarRepository;
import racingcar.server.port.out.MemoryCarRepository;
import racingcar.server.service.CarService;

public class ServerConfig {
    private CarRepository getRepository() {
        return new MemoryCarRepository();
    }
    private CarService getService() {
        return new CarService(getRepository());
    }
    public void addRouter(CommonConfig commonConfig) {
        ServerRouter serverRouter = commonConfig.getServerRouter();
        serverRouter.addRoute(RouterName.SAVE,(request)->new SaveHandler(getService()).saveCarNames(request));
    }
}

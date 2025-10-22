package racingcar.common;

public class CommonConfig {
    private final Router router = new RouterImpl();
    public ClientRouter getClientRouter() {
        return router;
    }
    public ServerRouter getServerRouter() {
        return router;
    }
}

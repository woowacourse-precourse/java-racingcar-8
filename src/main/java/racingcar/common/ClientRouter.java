package racingcar.common;

public interface ClientRouter {
    <T> T getResponse(RouterName route,String request,Class<T> type);
}

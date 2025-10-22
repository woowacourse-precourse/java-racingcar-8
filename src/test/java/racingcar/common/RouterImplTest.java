package racingcar.common;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RouterImplTest {
    private Router router;

    @BeforeEach
    void setUp() {
        router = new RouterImpl();
    }

    @Test
    @DisplayName("라우팅는 핸들러가 추가되어야한다.")
    void route() {
        router.addRoute(RouterName.PLAY, (request) ->()->"value");
    }
    @Test
    @DisplayName("라우팅이 겹치면 예외를 나오게 한다.")
    void route12() {
        router.addRoute(RouterName.PLAY, (request) ->()->"value");
        Assertions.assertThatThrownBy(()->router.addRoute(RouterName.PLAY, (request) ->()->"value")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("추가된 라우팅은 사용가능하다.")
    void route1() {
        int expect = 10;
        router.addRoute(RouterName.PLAY, (request) ->()->expect);
        int result = router.getResponse(RouterName.PLAY, "helloworld", Integer.class);
        Assertions.assertThat(result).isEqualTo(expect);
    }
    @Test
    @DisplayName("라우팅이 되지않았는데 접근하는 경우, 예외를 반환")
    void route2() {
        Assertions.assertThatCode(() -> router.getResponse(RouterName.PLAY, "helloworld", Response.class)).isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("라우팅이 널인경우, 예외를 반환")
    void route234() {
        Assertions.assertThatCode(() -> router.getResponse(null, "helloworld", Response.class)).isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("응답타입에 맞으면 값으로 변환가능하다.")
    void route3() {
        List<String> expect = List.of("hello", "world");
        router.addRoute(RouterName.PLAY, (request) -> () -> expect);
        List<String>result = router.getResponse(RouterName.PLAY, "helloworld", List.class);
        Assertions.assertThat(result).isEqualTo(expect);
    }
    @Test
    @DisplayName("응답타입이 맞지않으면 ClassCastException예외가 나온다.")
    void route4() {
        router.addRoute(RouterName.PLAY, (request) -> () -> List.of("hello", "world"));
        Assertions.assertThatThrownBy(()->router.getResponse(RouterName.PLAY, "helloworld", Integer.class)).isInstanceOf(ClassCastException.class);
    }
}
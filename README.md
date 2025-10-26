# java-racingcar-precourse

# 구현할 기능

- 메인 모듈
    - [x]  프로그램 시작 출력
    - [ ]  서브 모듈 호출
    - [ ]  결과 출력
- 입력 처리 모듈
    - [x]  입력 처리
    - [x]  입력값 검증
- 자동차 모듈
    - [ ]  자동차 클래스 구성
    - [ ]  이동
    - [ ]  현재 상태 출력
- 리팩토링
    - [ ]  가독성/중복 확인
    - [ ]  코드 컨벤션 확인
- 테스트
    - [x]  커스텀 테스트 추가

# 설계
## 흐름 설계

- 입력 처리
    - 입력 받기
    - 입력값 검증
- 자동차 생성
- 경기 진행
    - 랜덤 값 구하기
    - 전진시키기
    - 중간값 출력
- 우승자 판별
- 결과 출력

## 모듈 설계

### 메인 모듈

동작

- 프로그램 시작
- 서브 모듈 호출
- 결과 출력

### 입력 처리 모듈

동작

- 입력 처리
- 입력값 검증

### 자동차 모듈

동작

- 이동
- 현재 상태 출력

상태

- 자동차 이름
- 남은 이동 횟수
- 현재 이동 거리

## 기존 테스트 코드 분석

```java
		private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

		@Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
```

`assertRandomNumberInRangeTest`는 다음과 같다.

```java
  public static void assertRandomNumberInRangeTest(
        final Executable executable,
        final Integer value,
        final Integer... values
    ) {
        assertRandomTest(
            () -> Randoms.pickNumberInRange(anyInt(), anyInt()),
            executable,
            value,
            values
        );
    }

  private static <T> void assertRandomTest(
        final Verification verification,
        final Executable executable,
        final T value,
        final T... values
    ) {
        assertTimeoutPreemptively(RANDOM_TEST_TIMEOUT, () -> {
            try (final MockedStatic<Randoms> mock = mockStatic(Randoms.class)) {
                mock.when(verification).thenReturn(value, Arrays.stream(values).toArray());
                executable.execute();
            }
        });
    }
```

Randoms 클래스에서 랜덤값이 골라지면 4, 3을 반환하도록 모킹한 뒤 입력값이 `"pobi,woni", "1"`인 Application.main()을 실행한다. 그러면 내부 로직상 pobi 자동차는 전진, woni 자동차는 전진하지 못해서 pobi 자동차가 최종 우승자가 된다.

value와 values를 따로 두는 이유가 궁금해서 찾아보니까 최소한 하나의 값은 필수로 받고 그 이후부터는 옵션으로 처리하는 메서드 디자인 패턴이라고 한다.

## 테스트 코드 작성

우승자가 여러 명인 경우를 테스트한다. 우승자는 입력된 순서대로 출력한다.

둘 다 전진하는 경우, 아무도 전진하지 않는 경우(즉 우승자의 이동 거리가 0인 경우) 둘 다 중복 우승으로 처리했다.

추가로 `STOP`이라는 상수의 변수명이 ‘이동하지 않는다’라는 의미와는 다른 것 같아서 `STAY`로 변경했다.

# 자동차 경주

## 기능 목록
- [x] 경주할 자동차 이름을 쉼표(,)로 구분해 입력받고 각 이름은 1자 이상 5자 이하로 검증합니다.
- [x] 시도할 횟수를 입력받고 1 이상의 정수인지 검증합니다.
- [x] 각 라운드마다 0~9 사이 난수를 뽑아 값이 4 이상인 자동차만 한 칸 전진합니다.
- [x] 차수별 실행 결과를 `이름 : ----` 형태로 출력합니다(라운드 사이 빈 줄 출력).
- [x] 최종 우승자를 `최종 우승자 : {이름[, 이름...]}` 형식으로 출력합니다.
- [x] 잘못된 입력 시 `IllegalArgumentException`을 던지고 `Application`이 `[ERROR] {메시지}`를 출력한 뒤 예외를 재전파합니다(`System.exit()` 금지).

## 실행 방법
- Java 21 확인: `java -version`
- 테스트: mac/Linux `./gradlew clean test`, Windows `gradlew.bat clean test`

## 커밋 컨벤션(AngularJS)
- `docs(readme): ...`
- `test(racing): ...`
- `feat(app): ...`
- `feat(domain): ...`
- `refactor(domain): ...`

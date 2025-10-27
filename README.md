# java-racingcar-precourse

## 1. 입력 파싱 및 검증
- 자동차 이름 문자열(쉼표 구분) 파싱
- 이름 공백 제거 및 길이 1~5 제한, 중복/빈값/공백-only 금지
- 시도 횟수 입력 파싱(양의 정수)
- 잘못된 입력은 IllegalArgumentException 발생

## 2. 도메인 모델 정의
- Car(name, position) 불변 규칙(이름 검증 포함)
- Cars 컬렉션(중복 이름 금지, 일괄 이동/최대값 계산)
- 위치는 정수, 전진은 +1

## 3. 이동 전략 분리(의존성 역전)
- MoveStrategy 인터페이스(전진 여부 boolean)
- RandomMoveStrategy: Randoms.pickNumberInRange(0, 9) >= 4면 전진

## 4. 라운드 진행
- 시도 횟수만큼 반복하여 모든 차 이동
- 각 라운드 종료 시 상태 스냅샷 확보(출력용)

## 5. 우승자 계산
- 최대 위치 구하고 그 위치의 차들 이름을 모두 반환(공둥 우승 지원)

## 6. 출력 포맷
- 차수별 실행 결과: 이름 : ---- 형식(위치만큼 -)
- 최종 우승자: 최종 우승자 : pobi, jun

## 7. 애플리케이션 흐름 분리
- Application(main), RacingController(입력->진행->출력)
- InputView, ResultView로 IO 분리

## 8. 예외/경계값 정책
- 이름 5자 초과, 빈 문자열, 공백-only, 중복 이름 -> 예외
- 시도 횟수 0 이하/숫자 아님 -> 예외
- 예외 시 애플리케이션 종료(추가 처리 없이 예외 던짐)

## 9. 테스트(JUnit5 + AssertJ)
- 파싱/검증, 도메인 이동 로직(StubMoveStrategy로 결정성), 우승자 계산, 포맷 일부
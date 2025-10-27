# java-racingcar-precourse

## 구현할 기능 목록

### 입력
- `Console.readLine()`으로 입력 받기
- ',' 구분자로 문자열 분리
- 이름은 최대 5자
- 두번 째 라인은 숫자 입력

### 전진 처리
- 각 차수별 각 차에 대하여 실행
- 'Randoms.pickNumberInRange()'으로 0~9 사이 랜덤 값 추출
- 4 이상인 경우에 대하여 무작위 전진
- 전진할 때 마다 카운트
- 각 차수마다 카운트 가장 많이 한 사람 카운트

### 결과 출력
 - 총 차수에 대하여 가장 카운트 많이 한 사람 출력(중복 가능)

### 예외 처리
- 잘못된 값 입력시 IllegalArgumentException 발생

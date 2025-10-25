# java-racingcar-precourse

---

# 🏎️ 자동차 경주 - 기능 목록

### 1. 입력
- [x] `camp.nextstep.edu.missionutils.Console.readLine()`을 활용해 사용자 입력 처리

---

### 출력
- print(String message) 함수, enum을 통해 메시지를 관리하고 매개변수로 message를 받는다.
    - [x] `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)` 출력
    - [x] `시도할 횟수는 몇 회인가요?` 출력


- [ ] `실행 결과`를 출력하는 함수 (출력 전 줄바꿈을 한 번 한다)
- [ ] 경주할 자동차들의 전진 내용
- [ ] `최종 우승자 : `와 자동차 이름(들) 출력 -> 공동 우승 가능 (쉼표`(,)`를 이용하여 구분)

---

### 자동차
- [x] 이름 필드 선언 -> `List`로 저장
- [ ] 점수 필드 선언 -> `List`로 저장
- [ ] 자동차 이름을 반환하는 함수 -> 전진하는 자동차 출력 시 자동차 이름도 출력

---

### 파싱
- [x] 자동차 이름을 쉼표(,)를 기준으로 구분

---

### 검증 (조건)
- [ ] 무작위 값이 4 이상일 경우 -> boolean 함수
- [ ] 자동차들의 합계 비교 -> 가장 큰 값 (여러 대일 수 있다.)

---

### 계산
- [ ] 무작위 값을 구함 -> `Randoms.pickNumberInRange(0, 9);` 
  - `camp.nextstep.edu.missionutils.Randoms`의 `pickNumberInRange()`를 활용
- [ ] 경주할 때마다 우승자 +1 (자동차 개별 합계)

---

### 예외 처리
- [x] 입력 값이 비어있으면(`null or blank()`) -> X `IllegalArgumentException` 
- [x] 예외 메시지는 `enum`을 통해 관리, 예외 클래스를 역할에 따라 분리하기
- [x] 파싱된 자동차 이름이 5자 이하이고, `(영어, 숫자)`로만 구성되어 있는지 -> X `IllegalArgumentException`
- [ ] 입력 값이 구분자로만 구성되어 있는 경우, 리스트가 비어짐 -> X `IllegalArgumentException`
- [ ] 자동차 경주이므로 자동차는 2대 이상이어야 한다.
- [ ] 이동 횟수 입력 값이 숫자인지, 숫자라면 0이 아니고 최댓값을 넘지 않는지 -> X `IllegalArgumentException`

---
# java-racingcar-precourse
---
# 구현할 기능 목록
---
## View
### 입력
- [X] 사용자로부터 쉼표를 기준으로 자동차의 이름을 입력받는다.
- [X] 사용자로부터 시도할 횟수를 입력받는다.
### 출력
- [X] 차수별 실행 결과를 포맷에 맞추어 출력한다.
- [X] 단독 우승자를 포맷에 맞추어 출력한다.
- [X] 공동 우승자를 포맷에 맞추어 출력한다.
---
## Model
- [X] 차수마다 0~9 사이의 랜덤한 숫자를 구한다.
- [X] 랜덤한 숫자를 4 이상인지 판별한다.
- [X] 판별 결과에 따라, 자동차를 전진시킨다.
- [X] 차수 종료 후, 우승자를 선별한다.
---
## 예외 처리
- [X] 자동차의 개수가 1개 이하이면, IllegalArgumentException을 발생시킨다.
- [X] 자동차 이름이 5자를 초과하면, IllegalArgumentException을 발생시킨다.
- [ ] 자동차 이름이 중복되면, IllegalArgumentException을 발생시킨다.
- [X] 자동차 이름이 공백이라면, IllegalArgumentException을 발생시킨다.
- [ ] 시도할 횟수가 0 이하인 경우, IllegalArgumentException을 발생시킨다.
- [ ] 시도할 횟수가 숫자가 아닌 경우, IllegalArgumentException을 발생시킨다.
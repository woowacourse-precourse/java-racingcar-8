# java-racingcar-precourse
입력: 경주할 자동차 이름들을 쉼표(,) 기준으로 입력
1. [x] 각 이름은 공백 제거 후 1~5자 이내
2. [x] 빈 문자열, 공백만 있는 이름, 6자 이상 이름이 하나라도 있으면 IllegalArgumentException
3. [x] 입력: 시도할 횟수를 입력
4. [x] 정수 이며 1 이상
5. [x] 숫자가 아니거나 1 미만이면 IllegalArgumentException
6. [x] 게임 규칙: 매 시도마다 각 자동차는 0~9 중 무작위 숫자를 뽑고, 값이 4 이상이면 전진
7. [x] 출력: 매 시도 후 차수별 실행 결과를 자동차 이름과 함께 -로 위치를 시각화해 출력한다. 예) pobi : ---
8. [x] 종료 출력: 최종 우승자(들)를 ,로 구분해 출력한다. 예) 최종 우승자 : pobi, jun
9. [x] 예외 발생 시: IllegalArgumentException을 던지고 애플리케이션은 종료한다. (System.exit() 호출 금지)
10. [x] Random/Console: camp.nextstep.edu.missionutils.Randoms, Console 사용
11. [x] 난수: Randoms.pickNumberInRange(0, 9)
12. [x] 입력: Console.readLine()
13. [x] JDK 21, 들여쓰기 깊이 2 이내, 3항 연산자 금지, 메서드 단일 책임/작게 유지
14. [x] JUnit5 + AssertJ 테스트 작성
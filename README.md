# java-racingcar-precourse

[⭐️Application] 
안내문 출력
→ 자동차 이름 입력
→ 시도 횟수 입력 
→ RacingGame.start() 실행 
→ 각 라운드별 이동 결과 출력 
→ 최종 우승자 출력

[⭐️RacingGame]
입력값 검증
→ 난수 기반 이동 로직
→ 출력 형식 구성
→ 예외 처리

[입력 단계]
[✅] 경주할 자동차 이름 입력받기 
    • camp.nextstep.edu.missionutils.Console.readLine() 사용
    • 쉼표로 구분
    • 이름 길이는 1~5자, 공백 및 중복 불가
    • 잘못된 입력은 IllegalArgumentException 발생 후 프로그램 종료
[✅] 시도할 횟수 입력받기
    • 자연수만 허용(0, 음수, 문자, 공백 입력 시 예외 발생)

[게임 실행 단계]
[✅] 매 시도마다 모든 자동차는 난수를 한 번 추출
    • Randoms.pickNumberInRange(0, 9) 사용
    • 값이 4이상이면 전진, 미만이면 정지
[✅] 각 라운드마다 이동 결과 출력

[결과 출력 단계]
[✅] 모든 시도 종료 후 최대 이동 거리 계산
[✅] 최대 이동 거리를 가진 자동차(복수 가능) 출력

[예외 처리 단계]
[✅] IllegalArgumentException 발생 후 종료하는 경우
    • 자동차 이름이 1~5자 범위를 벗어남(이름에 공백이 포함됨)
    • 이름이 중복되고, 입력값이 비어있거나 null임
    • 시도 횟수가 자연수가 아님
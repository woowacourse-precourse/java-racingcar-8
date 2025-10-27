# 🚗 2주차 미션 - 자동차 경주

## 📋 기능 목록

- [x] 자동차 클래스 구현
    - [x] 자동차 전진 기능 구현
    - [x] 자동차 이름 부여 기능 구현
    - [x] 자동차 상태 출력 기능 구현
- [x] 사용자 입력 기능 구현
    - [x] 사용자가 올바른 값을 입력했는지 검증
    - [x] main 코드에서 실제 자동차 이동 구현
- [x] 우승자 출력 기능 구현
- [x] 해당 기능을 검증할 테스트 코드 작성
    - [x] 자동차 전진 기능 테스트 코드 작성
    - [x] 자동차 이름 부여 기능 테스트 코드 작성
    - [x] 자동차 상태 출력 기능 테스트 코드 작성
    - [x] 사용자 입력 값 검증 테스트 코드 작성
    - [x] 우승자 출력 기능 테스트 코드 작성
- [ ] 코드 리팩토링
    - [ ] `자바 코드 컨벤션`에 부합하도록 리팩토링

## 🔎 요구사항 점검

- [x] 기능을 구현하기 전 `기능 목록`을 작성하였는가?
- [ ] 프로그램 실행의 시작점은 `Application`의`main()`인가?
- [ ] 사용자가 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의`readLine()`을 활용했는가?
- [ ] 랜덤 값 추출은 `camp.nextstep.edu.missionutils.Randoms`의`pickNumberInRange()`를 활용했는가?
- [ ] `build.gradle` 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 `외부 라이브러리`는 사용하지 않았는가?
- [ ] 프로그램 종료 시 `System.exit()`를 호출하지 않았는가?
- [ ] [AngularJS Git Commit Message Conventions](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)에 맞춰
  `Commit Message`를 작성하였는가?
- [ ] [Java Style Guide](https://github.com/woowacourse/woowacourse-docs/tree/main/styleguide/java)에 맞춰 `자바 코드 컨벤션`을
  지켰는가?
- [ ] `JDK21`로 실행이 되는가?
- [ ] 구현한 기능은 `테스트 코드`를 통과하는가?
- [ ] 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되는가?


- [ ] `indent`의 `depth`가 3을 넘지 않았는가? (2까지만)
- [ ] `3항 연산자`를 사용하지 않았는가?
- [ ] 함수가 `한 가지일`만 하도록 최대한 작게 만들었는가?
- [ ] `JUnit 5`와 `AssertJ`를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 테스트 코드로 확인했는가?

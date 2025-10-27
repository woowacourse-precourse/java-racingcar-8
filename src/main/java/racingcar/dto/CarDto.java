package racingcar.dto;

// 'getter/setter 미사용' 규칙에 따라 도메인 객체 대신 DTO를 전달합니다
public record CarDto(String name, int position) {
}


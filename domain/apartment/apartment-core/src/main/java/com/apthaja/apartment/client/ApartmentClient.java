package com.apthaja.apartment.client;

/**
 * 아파트 외부 통신용 포트 (Port)
 * 
 * 헥사고날 아키텍처의 포트 역할을 수행하는 순수 자바 인터페이스입니다.
 * 외부 API 연동 기술 부속(apartment-client)에서 이 인터페이스를 구현합니다.
 * 
 * DIP(의존성 역전 원칙)에 따라, 비즈니스 로직(ApartmentService)은
 * 이 인터페이스에만 의존하며, 실제 구현체에 대해서는 알지 못합니다.
 */
public interface ApartmentClient {

    /**
     * 아파트 정보를 외부 API에서 조회합니다.
     * 
     * @param apartmentCode 아파트 코드
     * @return 아파트 정보
     */
    ApartmentInfo getApartmentInfo(String apartmentCode);

    /**
     * 아파트 정보 DTO
     */
    record ApartmentInfo(
        String code,
        String name,
        String address,
        String buildDate,
        Integer totalHouseholds
    ) {}
}

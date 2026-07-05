package com.apthaja.apartment.domain;

import com.apthaja.apartment.client.ApartmentClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 아파트 비즈니스 서비스
 * 
 * 핵심 비즈니스 규칙 및 정책을 처리하는 도메인 서비스입니다.
 * 기술 의존성이 0%로, 순수 비즈니스 로직만 포함합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApartmentService {

    private final ApartmentClient apartmentClient;

    /**
     * 아파트 정보를 조회하고 비즈니스 규칙을 적용합니다.
     * 
     * @param apartmentCode 아파트 코드
     * @return 처리된 아파트 정보
     */
    public ApartmentClient.ApartmentInfo getApartmentWithBusinessRule(String apartmentCode) {
        log.info("아파트 정보 조회 시작: {}", apartmentCode);
        
        // 포트를 통해 외부 API 호출 (구현체는 apartment-client 모듈에 있음)
        ApartmentClient.ApartmentInfo apartmentInfo = apartmentClient.getApartmentInfo(apartmentCode);
        
        // 비즈니스 규칙 적용
        log.info("비즈니스 규칙 적용: {}", apartmentInfo.name());
        
        return apartmentInfo;
    }
}

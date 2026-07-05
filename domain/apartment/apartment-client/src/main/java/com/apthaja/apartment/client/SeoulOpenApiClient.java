package com.apthaja.apartment.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * 서울 열린데이터 광장 API 클라이언트 구현체
 * 
 * apartment-core의 ApartmentClient 인터페이스를 구현하는 어댑터입니다.
 * 헥사고날 아키텍처의 어댑터 역할을 수행합니다.
 */
@Slf4j
@Component
public class SeoulOpenApiClient implements ApartmentClient {

    private final WebClient webClient;

    public SeoulOpenApiClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("http://openapi.seoul.go.kr:8088")
                .build();
    }

    @Override
    public ApartmentInfo getApartmentInfo(String apartmentCode) {
        log.info("서울 열린데이터 광장 API 호출: {}", apartmentCode);
        
        // 실제 API 호출 로직 (WebClient 사용)
        // ApartmentInfo response = webClient.get()
        //         .uri("/path/to/api/{code}", apartmentCode)
        //         .retrieve()
        //         .bodyToMono(ApartmentInfo.class)
        //         .block();
        
        // 예시 반환값
        return new ApartmentInfo(
                apartmentCode,
                "샘플 아파트",
                "서울시 강남구",
                "2020-01-01",
                500
        );
    }
}

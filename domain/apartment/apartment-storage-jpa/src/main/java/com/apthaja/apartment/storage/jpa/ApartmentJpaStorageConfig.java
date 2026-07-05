package com.apthaja.apartment.storage.jpa;

import com.apthaja.storage.jpa.JpaStorageConfig;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * 아파트 도메인 JPA 스토리지 설정
 * 
 * storage-jpa-core를 상속받아 아파트 도메인의 엔티티와 리포지토리 경로만 추가 등록합니다.
 * 이를 통해 멀티 영속성 스캔이 가능해집니다.
 */
@Configuration
@EntityScan(basePackages = {
    "com.apthaja.apartment.model.entity"
})
@EnableJpaRepositories(basePackages = {
    "com.apthaja.apartment.model.repository"
})
public class ApartmentJpaStorageConfig extends JpaStorageConfig {
    // storage-jpa-core의 설정을 상속받아 아파트 도메인 전용 경로만 추가
}

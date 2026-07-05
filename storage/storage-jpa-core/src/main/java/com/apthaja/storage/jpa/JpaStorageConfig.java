package com.apthaja.storage.jpa;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

/**
 * JPA 스토리지 코어 설정
 * 
 * 이 설정은 순수 인프라/기술 계층으로, 비즈니스 단어가 진입하지 않도록 주의해야 합니다.
 * 개별 도메인 storage 모듈들이 이 설정을 상속받아 자신의 엔티티/리포지토리 경로만 추가 등록합니다.
 */
@Configuration
@EnableTransactionManagement
public class JpaStorageConfig {

    /**
     * 개별 도메인 storage 모듈에서 이 클래스를 상속받아
     * @EntityScan과 @EnableJpaRepositories의 basePackages를 오버라이드하여
     * 해당 도메인의 엔티티와 리포지토리 경로를 추가 등록합니다.
     */
}

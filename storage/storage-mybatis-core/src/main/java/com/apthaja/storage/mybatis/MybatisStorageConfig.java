package com.apthaja.storage.mybatis;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * MyBatis 스토리지 코어 설정
 * 
 * 이 설정은 순수 인프라/기술 계층으로, 비즈니스 단어가 진입하지 않도록 주의해야 합니다.
 * 개별 도메인 storage 모듈들이 이 설정을 상속받아 자신의 Mapper 경로만 추가 등록합니다.
 */
@Configuration
public class MybatisStorageConfig {

    /**
     * 개별 도메인 storage 모듈에서 이 클래스를 상속받아
     * @MapperScan의 basePackages를 오버라이드하여
     * 해당 도메인의 Mapper 인터페이스 경로를 추가 등록합니다.
     */
}

package com.apthaja.areacode.storage.mybatis;

import com.apthaja.storage.mybatis.MybatisStorageConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * 법정동 코드 도메인 MyBatis 스토리지 설정
 * 
 * storage-mybatis-core를 상속받아 법정동 코드 도메인의 Mapper 경로만 추가 등록합니다.
 * 이를 통해 멀티 영속성 스캔이 가능해집니다.
 */
@Configuration
@MapperScan(basePackages = {
    "com.apthaja.areacode.model.mapper"
})
public class AreaCodeMybatisStorageConfig extends MybatisStorageConfig {
    // storage-mybatis-core의 설정을 상속받아 법정동 코드 도메인 전용 경로만 추가
}

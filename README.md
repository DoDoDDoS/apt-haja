# Apt-Haja 프로젝트

헥사고날(포트 앤 어댑터) 아키텍처와 도메인 기반 세로형 격리를 적용한 멀티모듈 Spring Boot 프로젝트입니다.

## 아키텍처 철학

- **헥사고날 아키텍처**: 포트(인터페이스)와 어댑터(구현체) 분리로 의존성 역전 원칙(DIP) 적용
- **도메인 기반 세로형 격리**: 비즈니스 도메인별로 독립적인 모듈 구성
- **멀티 영속성**: JPA와 MyBatis를 혼합 사용하여 각 도메인에 최적화된 저장 기술 선택

## 프로젝트 구조

```
apt-haja/
├── gradle/
│   └── libs.versions.toml             # 중앙 버전 관리
├── settings.gradle.kts                   # 모듈 구조 정의
├── build.gradle.kts                      # 루트 프로젝트 설정
│
├── global-utils/                         # 공통 유틸 모듈 (비즈니스 의존성 없음)
│
├── storage/                              # 순수 인프라/기술 계층
│   ├── storage-jpa-core/                 # JPA DB 설정 독점
│   └── storage-mybatis-core/             # MyBatis DB 설정 독점
│
├── domain/                               # 도메인 레이어
│   ├── member/                           # 회원 도메인
│   │   ├── member-core/                  # 비즈니스 심장부 (기술 의존성 0%)
│   │   └── member-storage-jpa/          # JPA 저장 기술 부속
│   │
│   ├── apartment/                        # 아파트 도메인
│   │   ├── apartment-core/               # 비즈니스 심장부 + 포트 인터페이스
│   │   ├── apartment-storage-jpa/        # JPA 저장 기술 부속
│   │   └── apartment-client/             # 외부 API 연동 기술 부속
│   │
│   └── legally-designated-area-code/     # 법정동 코드 도메인
│       ├── area-code-core/               # 비즈니스 심장부
│       └── area-code-storage-mybatis/    # MyBatis 저장 기술 부속
│
├── apt-haja-api/                         # 고객용 REST API 서버
├── apt-haja-batch/                       # 대용량 데이터 수집 배치
└── apt-haja-web/                         # 사내 어드민 웹 서버
```

## 핵심 설계 패턴

### 1. DIP(의존성 역전 원칙) 예시 - 아파트 도메인

**apartment-core (포트 인터페이스)**
```java
// ApartmentClient.java - 순수 자바 인터페이스
public interface ApartmentClient {
    ApartmentInfo getApartmentInfo(String apartmentCode);
}
```

**apartment-client (어댑터 구현체)**
```java
// SeoulOpenApiClient.java - WebClient를 사용한 실제 구현체
@Component
public class SeoulOpenApiClient implements ApartmentClient {
    // 외부 API 호출 로직
}
```

**apartment-core (비즈니스 서비스)**
```java
// ApartmentService.java - 인터페이스에만 의존
@Service
public class ApartmentService {
    private final ApartmentClient apartmentClient; // 구현체가 아닌 인터페이스에 의존
}
```

### 2. 멀티 영속성 스캔 설정

**storage-jpa-core (기본 설정)**
```java
@Configuration
@EnableTransactionManagement
public class JpaStorageConfig {
    // 기본 JPA 설정
}
```

**apartment-storage-jpa (도메인 전용 경로 추가)**
```java
@Configuration
@EntityScan(basePackages = "com.apthaja.apartment.model.entity")
@EnableJpaRepositories(basePackages = "com.apthaja.apartment.model.repository")
public class ApartmentJpaStorageConfig extends JpaStorageConfig {
    // 아파트 도메인의 엔티티/리포지토리 경로만 추가
}
```

## 실행 애플리케이션별 DB 연결

### apt-haja-api (Live DB)
```yaml
spring:
  datasource:
    url: jdbc:mysql://live-db.apthaja.com:3306/apthaja_live
```

### apt-haja-batch (Master DB)
```yaml
spring:
  datasource:
    url: jdbc:mysql://master-db.apthaja.com:3306/apthaja_master
```

### apt-haja-web (Admin DB)
```yaml
spring:
  datasource:
    url: jdbc:mysql://admin-db.apthaja.com:3306/apthaja_admin
```

## 빌드 및 실행

```bash
# Gradle Wrapper 생성 (최초 1회)
gradle wrapper --gradle-version 8.5

# 전체 프로젝트 빌드
./gradlew build

# 특정 모듈 실행
./gradlew :apt-haja-api:bootRun
./gradlew :apt-haja-batch:bootRun
./gradlew :apt-haja-web:bootRun
```

## 의존성 관리

모든 라이브러리 버전은 `gradle/libs.versions.toml`에서 중앙 관리됩니다.

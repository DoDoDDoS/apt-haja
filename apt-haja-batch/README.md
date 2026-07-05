# Spring Batch Project

Spring Boot 3.2 + Spring Batch 기반의 배치 애플리케이션 초기 프로젝트입니다.

## 기술 스택

- Java 17
- Spring Boot 3.2.0
- Spring Batch
- Spring Data JPA
- H2 Database (개발용)
- MySQL (운영용)
- Lombok

## 프로젝트 구조

```
spring-batch-project/
├── src/
│   ├── main/
│   │   ├── java/com/example/batch/
│   │   │   ├── BatchApplication.java          # 메인 애플리케이션
│   │   │   ├── config/
│   │   │   │   └── BatchConfig.java          # 배치 설정
│   │   │   └── job/
│   │   │       └── SampleJobConfig.java      # 샘플 배치 잡
│   │   └── resources/
│   │       └── application.yml               # 애플리케이션 설정
├── build.gradle                              # Gradle 빌드 설정
└── settings.gradle                           # Gradle 설정
```

## 실행 방법

### Gradle Wrapper 생성 (최초 1회)

```bash
gradle wrapper --gradle-version 8.5
```

### 애플리케이션 실행

```bash
./gradlew bootRun
```

또는 IDE에서 `BatchApplication` 클래스의 `main` 메서드를 실행합니다.

## 설정

### application.yml

- `spring.batch.job.enabled`: 애플리케이션 시작 시 자동으로 잡 실행 여부
- `spring.batch.job.name`: 실행할 잡 이름
- `spring.datasource.*`: 데이터베이스 설정 (기본: H2 인메모리)

## 새로운 배치 잡 추가

1. `job` 패키지에 새로운 Config 클래스 생성
2. `@Configuration` 어노테이션 추가
3. `Job`과 `Step` 빈 정의

```java
@Configuration
@RequiredArgsConstructor
public class NewJobConfig {
    
    private final JobBuilderFactory jobBuilderFactory;
    private final StepBuilderFactory stepBuilderFactory;
    
    @Bean
    public Job newJob() {
        return jobBuilderFactory.get("newJob")
                .incrementer(new RunIdIncrementer())
                .start(newStep())
                .build();
    }
    
    @Bean
    public Step newStep() {
        return stepBuilderFactory.get("newStep")
                .tasklet((contribution, chunkContext) -> {
                    // 비즈니스 로직
                    return RepeatStatus.FINISHED;
                })
                .build();
    }
}
```

## 참고

- 배치 메타데이터는 H2 데이터베이스에 저장됩니다
- 운영 환경에서는 MySQL로 변경 필요

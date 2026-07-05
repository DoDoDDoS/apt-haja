rootProject.name = "apt-haja"

// 공통 유틸 모듈
include("global-utils")

// 스토리지 코어 모듈 (순수 인프라/기술 계층)
include("storage:storage-jpa-core")
include("storage:storage-mybatis-core")

// 회원 도메인
include("domain:member:member-core")
include("domain:member:member-storage-jpa")

// 아파트 도메인
include("domain:apartment:apartment-core")
include("domain:apartment:apartment-storage-jpa")
include("domain:apartment:apartment-client")

// 법정동 코드 도메인
include("domain:legally-designated-area-code:area-code-core")
include("domain:legally-designated-area-code:area-code-storage-mybatis")

// 실행 가능한 애플리케이션 모듈
include("apt-haja-api")
include("apt-haja-batch")
include("apt-haja-web")

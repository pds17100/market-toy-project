# Multi-stage build를 사용하여 이미지 크기 최적화
FROM eclipse-temurin:17-jdk-alpine AS build

WORKDIR /workspace/app

# Gradle 래퍼와 의존성 파일들을 먼저 복사 (캐싱 최적화)
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# 의존성 다운로드 (이 레이어는 소스코드 변경 시에도 캐시됨)
RUN ./gradlew dependencies --no-daemon

# 소스코드 복사
COPY src src

# 애플리케이션 빌드
RUN ./gradlew bootJar --no-daemon

# 실행 단계
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# upload 폴더 복사
COPY upload /app/upload

# 빌드된 jar 파일 복사
COPY --from=build /workspace/app/build/libs/*.jar app.jar


# 애플리케이션 실행을 위한 사용자 생성 (보안 강화)
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# 포트 노출
EXPOSE 8080

# 애플리케이션 실행
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
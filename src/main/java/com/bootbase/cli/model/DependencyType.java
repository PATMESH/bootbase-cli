package com.bootbase.cli.model;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public enum DependencyType {
    WEB("spring-boot-starter-web", "spring-boot-starter-web", "tomcat", "servlet"),
    WEBFLUX("spring-boot-starter-webflux", "spring-boot-starter-webflux", "webflux"),
    JPA("spring-boot-starter-data-jpa", "spring-boot-starter-data-jpa", "hibernate-core", "jakarta.persistence"),
    MONGODB("spring-boot-starter-data-mongodb", "spring-boot-starter-data-mongodb", "mongodb-driver"),
    REDIS("spring-boot-starter-data-redis", "spring-boot-starter-data-redis", "spring-boot-starter-data-redis-reactive", "lettuce-core", "jedis"),
    R2DBC("spring-boot-starter-data-r2dbc", "spring-boot-starter-data-r2dbc", "r2dbc"),
    KAFKA("spring-kafka", "spring-kafka", "kafka-clients"),
    RABBITMQ("spring-boot-starter-amqp", "spring-boot-starter-amqp", "amqp-client"),
    AOP("spring-boot-starter-aop", "spring-boot-starter-aop", "aspectjweaver"),
    SECURITY("spring-boot-starter-security", "spring-boot-starter-security", "spring-security-core"),
    VALIDATION("spring-boot-starter-validation", "spring-boot-starter-validation", "hibernate-validator"),
    TEST("spring-boot-starter-test", "spring-boot-starter-test", "junit-jupiter", "mockito-core"),
    EUREKA("spring-cloud-starter-netflix-eureka", "spring-cloud-starter-netflix-eureka", "eureka-client"),
    GATEWAY("spring-cloud-starter-gateway", "spring-cloud-starter-gateway", "spring-cloud-gateway"),
    CONFIG_CLIENT("spring-cloud-starter-config", "spring-cloud-starter-config", "spring-cloud-config-client"),
    ACTUATOR("spring-boot-starter-actuator", "spring-boot-starter-actuator", "micrometer-core"),
    BATCH("spring-boot-starter-batch", "spring-boot-starter-batch", "spring-batch-core"),
    MAIL("spring-boot-starter-mail", "spring-boot-starter-mail", "jakarta.mail");

    private final String primaryArtifact;
    private final Set<String> keywords;

    DependencyType(String primaryArtifact, String... keywords) {
        this.primaryArtifact = primaryArtifact;
        this.keywords = Arrays.stream(keywords).collect(Collectors.toSet());
    }

    public String getPrimaryArtifact() {
        return primaryArtifact;
    }

    public Set<String> getKeywords() {
        return keywords;
    }

    public static boolean containsDependency(String pomContent, DependencyType type) {
        String lowerContent = pomContent.toLowerCase();
        return type.keywords.stream().anyMatch(lowerContent::contains);
    }

    public boolean isWebTechnology() {
        return this == WEB || this == WEBFLUX;
    }

    public boolean isDataAccess() {
        return this == JPA || this == MONGODB || this == REDIS || this == R2DBC;
    }

    public boolean isMessaging() {
        return this == KAFKA || this == RABBITMQ;
    }

    public boolean isCloud() {
        return this == EUREKA || this == GATEWAY || this == CONFIG_CLIENT;
    }
}

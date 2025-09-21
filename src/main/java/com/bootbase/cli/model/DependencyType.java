package com.bootbase.cli.model;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public enum DependencyType {
    JPA("spring-boot-starter-data-jpa", "jpa", "hibernate"),
    KAFKA("spring-kafka", "kafka"),
    AOP("spring-boot-starter-aop", "aop", "aspectj"),
    WEB("spring-boot-starter-web", "web", "tomcat"),
    SECURITY("spring-boot-starter-security", "security");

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
}

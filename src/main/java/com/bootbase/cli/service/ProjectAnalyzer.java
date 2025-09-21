package com.bootbase.cli.service;

import com.bootbase.cli.model.DependencyType;
import com.bootbase.cli.model.ProjectStructure;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Service
public class ProjectAnalyzer {

    public ProjectStructure analyzeProject(Path projectPath, String basePackage) throws IOException {
        Set<DependencyType> dependencies = analyzeDependencies(projectPath);
        String basePackagePath = basePackage.replace(".", "/");

        List<String> standardFolders = generateStandardFolders(basePackagePath, dependencies);
        List<ProjectStructure.TemplateFile> templateFiles = generateTemplateFiles(dependencies);

        return new ProjectStructure(basePackage, basePackagePath, dependencies, standardFolders, templateFiles);
    }

    private Set<DependencyType> analyzeDependencies(Path projectPath) {
        Set<DependencyType> dependencies = new HashSet<>();

        try {
            Path pomPath = projectPath.resolve("pom.xml");
            if (Files.exists(pomPath)) {
                String pomContent = Files.readString(pomPath);

                for (DependencyType dep : DependencyType.values()) {
                    if (DependencyType.containsDependency(pomContent, dep)) {
                        dependencies.add(dep);
                        System.out.println("🔍 Detected dependency: " + dep.name());
                    }
                }
            } else {
                System.out.println("No pom.xml found, using standard structure only");
            }
        } catch (IOException e) {
            System.out.println("Could not read pom.xml, using standard structure only");
        }

        return dependencies;
    }

    private List<String> generateStandardFolders(String basePackagePath, Set<DependencyType> dependencies) {

        List<String> folders = new ArrayList<>(Arrays.asList(
                "src/main/java/" + basePackagePath + "/service",
                "src/main/java/" + basePackagePath + "/exception",
                "src/main/java/" + basePackagePath + "/utils",
                "src/main/java/" + basePackagePath + "/constants"
        ));

        if (isWebApplication(dependencies)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/controller",
                    "src/main/java/" + basePackagePath + "/dto/request",
                    "src/main/java/" + basePackagePath + "/dto/response",
                    "src/main/java/" + basePackagePath + "/validator"
            ));
        }

        if (dependencies.contains(DependencyType.JPA)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/entity",
                    "src/main/java/" + basePackagePath + "/repository"
            ));
        }

        if (dependencies.contains(DependencyType.MONGODB)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/document",
                    "src/main/java/" + basePackagePath + "/repository"
            ));
        }

        if (dependencies.contains(DependencyType.REDIS)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/cache",
                    "src/main/java/" + basePackagePath + "/cache/config"
            ));
        }

        if (dependencies.contains(DependencyType.KAFKA)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/kafka/producer",
                    "src/main/java/" + basePackagePath + "/kafka/consumer",
                    "src/main/java/" + basePackagePath + "/kafka/config"
            ));
        }

        if (dependencies.contains(DependencyType.AOP)) {
            folders.add("src/main/java/" + basePackagePath + "/aspect");
        }

        if (dependencies.contains(DependencyType.SECURITY)) {
            folders.addAll(Arrays.asList(
                    "src/main/java/" + basePackagePath + "/security/config",
                    "src/main/java/" + basePackagePath + "/security/jwt",
                    "src/main/java/" + basePackagePath + "/security/filter"
            ));
        }

        folders.addAll(Arrays.asList(
                "src/main/java/" + basePackagePath + "/mapper",
                "src/main/java/" + basePackagePath + "/factory"
        ));

        return folders;
    }

    private boolean isWebApplication(Set<DependencyType> dependencies) {
        return dependencies.contains(DependencyType.WEB) ||
                dependencies.stream().anyMatch(dep ->
                        dep.getKeywords().contains("webflux") ||
                                dep.getKeywords().contains("reactive"));
    }


    private List<ProjectStructure.TemplateFile> generateTemplateFiles(Set<DependencyType> dependencies) {
        List<ProjectStructure.TemplateFile> templates = new ArrayList<>();

        templates.add(new ProjectStructure.TemplateFile(
                "GlobalExceptionHandler.java.tpl", "GlobalExceptionHandler.java", "exception"));
        templates.add(new ProjectStructure.TemplateFile(
                "ApplicationConstants.java.tpl", "ApplicationConstants.java", "constants"));

        if (isWebApplication(dependencies)) {
            templates.add(new ProjectStructure.TemplateFile(
                    "APIResponse.java.tpl", "APIResponse.java", "dto/response"));
            templates.add(new ProjectStructure.TemplateFile(
                    "BaseController.java.tpl", "BaseController.java", "controller"));
        }

        if (dependencies.contains(DependencyType.REDIS)) {
            templates.add(new ProjectStructure.TemplateFile(
                    "RedisConfig.java.tpl", "RedisConfig.java", "cache/config"));
        }

        if (dependencies.contains(DependencyType.AOP)) {
            templates.add(new ProjectStructure.TemplateFile(
                    "LoggingAspect.java.tpl", "LoggingAspect.java", "aspect"));
        }

        if (dependencies.contains(DependencyType.SECURITY)) {
            templates.add(new ProjectStructure.TemplateFile(
                    "SecurityConfig.java.tpl", "SecurityConfig.java", "security/config"));
        }

        return templates;
    }
}
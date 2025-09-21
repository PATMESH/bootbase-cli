package com.bootbase.cli.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TemplateRenderer {

    public void renderTemplate(String templateName, String packageName, String outputPath) throws IOException {
        try {
            ClassPathResource resource = new ClassPathResource("templates/" + templateName);

            String content;
            if (resource.exists() && resource.isReadable()) {
                content = Files.readString(Paths.get(resource.getURI()));
            } else {
                System.out.println("Template not found: " + templateName + ", skipping...");
                return;
            }

            content = replacePlaceholders(content, packageName);

            Path outPath = Paths.get(outputPath);
            Files.createDirectories(outPath.getParent());

            Files.writeString(outPath, content);
            System.out.println("Created: " + outputPath);

        } catch (Exception e) {
            System.err.println("Failed to render template " + templateName + ": " + e.getMessage());
        }
    }

    private String replacePlaceholders(String content, String packageName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String author = System.getProperty("user.name", "Bootbase CLI");

        return content
                .replace("${packageName}", packageName)
                .replace("${timestamp}", timestamp)
                .replace("${author}", author)
                .replace("${year}", String.valueOf(LocalDateTime.now().getYear()));
    }
}
package com.bootbase.cli.service;

import com.bootbase.cli.model.ProjectStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FolderGenerator {

    @Autowired
    private TemplateRenderer templateRenderer;

    public void generateProjectStructure(ProjectStructure structure, Path projectPath) throws IOException {
        System.out.println("\n📁 Creating folder structure...");

        // Create folders
        for (String folder : structure.getStandardFolders()) {
            createFolder(projectPath.resolve(folder).toString());
        }

        System.out.println("\n📄 Generating template files...");

        // Generate template files
        for (ProjectStructure.TemplateFile templateFile : structure.getTemplateFiles()) {
            String outputPath = projectPath.resolve("src/main/java")
                    .resolve(structure.getBasePackagePath())
                    .resolve(templateFile.getRelativePath())
                    .resolve(templateFile.getOutputFileName())
                    .toString();

            templateRenderer.renderTemplate(
                    templateFile.getTemplateName(),
                    structure.getBasePackage(),
                    outputPath
            );
        }
    }

    public void createFolder(String folderPath) throws IOException {
        Path path = Paths.get(folderPath);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
            System.out.println("  📂 Created: " + folderPath);
        } else {
            System.out.println("  ✓ Exists: " + folderPath);
        }
    }
}
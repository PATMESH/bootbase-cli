package com.bootbase.cli.commands;

import com.bootbase.cli.service.FolderGenerator;
import com.bootbase.cli.service.ProjectAnalyzer;
import com.bootbase.cli.model.ProjectStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.nio.file.Path;
import java.nio.file.Paths;

@Component
@Command(
        name = "init",
        description = "Initialize base Spring Boot project structure with smart dependency detection",
        mixinStandardHelpOptions = true
)
public class InitCommand implements Runnable {

    @Autowired
    private FolderGenerator folderGenerator;

    @Autowired
    private ProjectAnalyzer projectAnalyzer;

    @Option(names = {"-p", "--package"},
            description = "Base package name (e.g., com.example.demo)",
            required = true)
    private String basePackage;

    @Option(names = {"-d", "--directory"},
            description = "Target directory (default: current directory)")
    private String targetDirectory = ".";

    @Option(names = {"--dry-run"},
            description = "Show what would be created without actually creating files")
    private boolean dryRun = false;

    @Override
    public void run() {
        try {
            Path projectPath = Paths.get(targetDirectory).toAbsolutePath();

            System.out.println("Initializing Spring Boot project structure...");
            System.out.println("Target directory: " + projectPath);
            System.out.println("Base package: " + basePackage);

            ProjectStructure structure = projectAnalyzer.analyzeProject(projectPath, basePackage);

            if (dryRun) {
                showDryRunOutput(structure);
                return;
            }

            folderGenerator.generateProjectStructure(structure, projectPath);

            System.out.println("\nProject base structure created successfully!");
            System.out.println("Happy coding...!");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private void showDryRunOutput(ProjectStructure structure) {
        System.out.println("\n Dry run - Would create:");
        System.out.println("\n Folders:");
        structure.getStandardFolders().forEach(folder ->
                System.out.println("  ├── " + folder));

        System.out.println("\n Template files:");
        structure.getTemplateFiles().forEach(file ->
                System.out.println("  ├── " + file.getRelativePath() + "/" + file.getOutputFileName()));

        System.out.println("\n Detected dependencies:");
        structure.getDependencies().forEach(dep ->
                System.out.println("  ├── " + dep.name()));
    }
}
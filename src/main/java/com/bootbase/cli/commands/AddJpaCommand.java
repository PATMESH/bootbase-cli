package com.bootbase.cli.commands;

import com.bootbase.cli.service.FolderGenerator;
import com.bootbase.cli.service.TemplateRenderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.nio.file.Paths;

@Component
@Command(
        name = "add-jpa",
        description = "Add JPA-specific folders and templates to existing project",
        mixinStandardHelpOptions = true
)
public class AddJpaCommand implements Runnable {

    @Autowired
    private FolderGenerator folderGenerator;

    @Autowired
    private TemplateRenderer templateRenderer;

    @Option(names = {"-p", "--package"},
            description = "Base package name",
            required = true)
    private String basePackage;

    @Option(names = {"-d", "--directory"},
            description = "Target directory (default: current directory)")
    private String targetDirectory = ".";

    @Override
    public void run() {
        try {
            System.out.println("🗄️  Adding JPA structure...");

            String packagePath = basePackage.replace(".", "/");
            String srcPath = targetDirectory + "/src/main/java/" + packagePath;

            folderGenerator.createFolder(srcPath + "/entity");
            folderGenerator.createFolder(srcPath + "/repository");

            templateRenderer.renderTemplate("BaseEntity.java.tpl", basePackage,
                    srcPath + "/entity/BaseEntity.java");
            templateRenderer.renderTemplate("BaseRepository.java.tpl", basePackage,
                    srcPath + "/repository/BaseRepository.java");

            System.out.println("JPA structure added successfully!");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}

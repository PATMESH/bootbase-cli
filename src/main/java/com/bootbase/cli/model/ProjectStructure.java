package com.bootbase.cli.model;

import java.util.List;
import java.util.Set;

public class ProjectStructure {
    private final String basePackage;
    private final String basePackagePath;
    private final Set<DependencyType> dependencies;
    private final List<String> standardFolders;
    private final List<TemplateFile> templateFiles;

    public ProjectStructure(String basePackage, String basePackagePath,
                            Set<DependencyType> dependencies,
                            List<String> standardFolders,
                            List<TemplateFile> templateFiles) {
        this.basePackage = basePackage;
        this.basePackagePath = basePackagePath;
        this.dependencies = dependencies;
        this.standardFolders = standardFolders;
        this.templateFiles = templateFiles;
    }

    public String getBasePackage() { return basePackage; }
    public String getBasePackagePath() { return basePackagePath; }
    public Set<DependencyType> getDependencies() { return dependencies; }
    public List<String> getStandardFolders() { return standardFolders; }
    public List<TemplateFile> getTemplateFiles() { return templateFiles; }

    public static class TemplateFile {
        private final String templateName;
        private final String outputFileName;
        private final String relativePath;

        public TemplateFile(String templateName, String outputFileName, String relativePath) {
            this.templateName = templateName;
            this.outputFileName = outputFileName;
            this.relativePath = relativePath;
        }

        public String getTemplateName() { return templateName; }
        public String getOutputFileName() { return outputFileName; }
        public String getRelativePath() { return relativePath; }
    }
}
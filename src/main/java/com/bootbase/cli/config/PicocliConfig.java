package com.bootbase.cli.config;

import com.bootbase.cli.commands.AddJpaCommand;
import com.bootbase.cli.commands.InitCommand;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import picocli.CommandLine;

@Configuration
public class PicocliConfig {

    @Bean
    public CommandLineRunner commandLineRunner(InitCommand initCommand, AddJpaCommand addJpaCommand) {
        return args -> {
            if (args.length == 0) {
                showWelcome();
                showUsage();
                System.exit(0);
            }

            try {
                String command = args[0];

                switch (command.toLowerCase()) {
                    case "init":
                        runInitCommand(initCommand, args);
                        break;
                    case "add-jpa":
                        runAddJpaCommand(addJpaCommand, args);
                        break;
                    case "--help":
                    case "-h":
                        showWelcome();
                        showUsage();
                        break;
                    default:
                        System.err.println("Unknown command: " + command);
                        showUsage();
                        System.exit(1);
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                System.exit(1);
            }
        };
    }

    private void runInitCommand(InitCommand initCommand, String[] args) {
        String[] commandArgs = new String[args.length - 1];
        System.arraycopy(args, 1, commandArgs, 0, args.length - 1);

        CommandLine commandLine = new CommandLine(initCommand);
        int exitCode = commandLine.execute(commandArgs);
        System.exit(exitCode);
    }

    private void runAddJpaCommand(AddJpaCommand addJpaCommand, String[] args) {
        String[] commandArgs = new String[args.length - 1];
        System.arraycopy(args, 1, commandArgs, 0, args.length - 1);

        CommandLine commandLine = new CommandLine(addJpaCommand);
        int exitCode = commandLine.execute(commandArgs);
        System.exit(exitCode);
    }

    private void showWelcome() {
        System.out.println("""
            ╔══════════════════════════════════════════════════╗
            ║                   BOOTBASE CLI                   ║
            ║          Spring Boot Project Generator           ║
            ╚══════════════════════════════════════════════════╝
            
             Quickly scaffold Spring Boot project structures
             Smart dependency detection from pom.xml
             Standard package organization
             Template generation for common patterns
            """);
    }

    private void showUsage() {
        System.out.println("""
            Usage: java -jar bootbase-cli.jar <command> [options]
            
            Commands:
              init     Initialize base Spring Boot project structure
              add-jpa  Add JPA-specific folders and templates
            
            Examples:
              java -jar bootbase-cli.jar init --package com.example.demo
              java -jar bootbase-cli.jar init --package com.mycompany.api --directory /path/to/project
              java -jar bootbase-cli.jar init --package com.example.demo --dry-run
              java -jar bootbase-cli.jar add-jpa --package com.example.demo
            
            Use 'java -jar bootbase-cli.jar <command> --help' for more information.
            """);
    }
}
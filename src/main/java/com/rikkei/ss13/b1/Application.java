package com.rikkei.ss13.b1;

import com.rikkei.ss13.b1.config.McpClientConfig;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final Map<String, String> postgresMcpClient;
    private final Map<String, String> filesystemMcpClient;

    public Application(Map<String, String> postgresMcpClient, Map<String, String> filesystemMcpClient) {
        this.postgresMcpClient = postgresMcpClient;
        this.filesystemMcpClient = filesystemMcpClient;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.err.println("=================================================");
        System.err.println("   MULTI-SERVER MCP CLIENT SETUP - BÀI 1 (SS13)");
        System.err.println("=================================================");
        System.err.println("Postgres MCP Client: " + postgresMcpClient);
        System.err.println("FileSystem MCP Client: " + filesystemMcpClient);
        System.err.println("=================================================");
    }
}

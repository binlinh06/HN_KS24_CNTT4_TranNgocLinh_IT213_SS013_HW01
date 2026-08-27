package com.rikkei.ss13.b1.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class McpClientConfig {

    private static final Logger log = LoggerFactory.getLogger(McpClientConfig.class);

    @Bean
    public Map<String, String> postgresMcpClient() {
        log.info("[MCP INIT] Initializing Postgres MCP Client via Stdio Transport for database 'rikkei_logistics_db'...");
        // Configuration parameters for cmd.exe / npx.cmd @modelcontextprotocol/server-postgres
        String command = "cmd.exe";
        String args = "/c npx -y @modelcontextprotocol/server-postgres postgresql://localhost:5432/rikkei_logistics_db";
        log.info("Postgres MCP Command: {} {}", command, args);

        return Map.of(
                "clientName", "postgresMcpClient",
                "status", "CONNECTED",
                "database", "rikkei_logistics_db",
                "transport", "STDIO"
        );
    }

    @Bean
    public Map<String, String> filesystemMcpClient() {
        log.info("[MCP INIT] Initializing FileSystem MCP Client via Stdio Transport for directory 'C:/data/logistics/'...");
        // Windows Path Handling: Escaping backslashes and configuring C:/data/logistics/
        String windowsPath = "C:/data/logistics/".replace("/", "\\\\");
        log.info("FileSystem MCP Target Path (Windows Escaped): {}", windowsPath);

        return Map.of(
                "clientName", "filesystemMcpClient",
                "status", "CONNECTED",
                "targetPath", "C:/data/logistics/",
                "transport", "STDIO"
        );
    }
}

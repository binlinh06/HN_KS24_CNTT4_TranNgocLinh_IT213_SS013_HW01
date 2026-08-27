package com.rikkei.ss13.b1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class McpClientConfigTest {

    @Autowired
    private Map<String, String> postgresMcpClient;

    @Autowired
    private Map<String, String> filesystemMcpClient;

    @Test
    @DisplayName("Verify both Postgres and FileSystem MCP Client beans are correctly configured")
    void testMcpClientsConfiguration() {
        assertNotNull(postgresMcpClient);
        assertEquals("postgresMcpClient", postgresMcpClient.get("clientName"));
        assertEquals("CONNECTED", postgresMcpClient.get("status"));

        assertNotNull(filesystemMcpClient);
        assertEquals("filesystemMcpClient", filesystemMcpClient.get("clientName"));
        assertEquals("CONNECTED", filesystemMcpClient.get("status"));
    }
}

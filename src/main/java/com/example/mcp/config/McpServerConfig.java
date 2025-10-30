package com.example.mcp.config;

import org.springframework.ai.mcp.server.McpServer;
import org.springframework.ai.mcp.server.transport.StdioServerTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for MCP Server.
 * Sets up server transport and core MCP components.
 */
@Configuration
public class McpServerConfig {

    /**
     * Configures MCP server with STDIO transport for communication.
     * Enables bidirectional communication via standard input/output streams.
     */
    @Bean
    public McpServer mcpServer() {
        return McpServer.builder()
                .serverInfo("spring-mcp-server", "1.0.0")
                .transport(new StdioServerTransport())
                .build();
    }
}

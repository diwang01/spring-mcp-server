package com.example.mcp.tool;

import org.springframework.ai.mcp.spec.McpSchema;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Example MCP tool demonstrating basic string manipulation.
 * Uses Java 21 features for clean, functional implementation.
 */
@Component
public class EchoTool {

    /**
     * Tool metadata describing the echo functionality.
     */
    @McpSchema.Tool(
        name = "echo",
        description = "Echoes back the provided message with optional prefix"
    )
    public record EchoInput(
        @McpSchema.ToolParam(description = "Message to echo", required = true)
        String message,
        
        @McpSchema.ToolParam(description = "Optional prefix to add", required = false)
        String prefix
    ) {}

    /**
     * Executes the echo operation with functional approach.
     * 
     * @param input the echo parameters
     * @return formatted echo response
     */
    public Map<String, Object> execute(EchoInput input) {
        String result = buildEchoMessage(input);
        
        return Map.of(
            "content", result,
            "isError", false
        );
    }

    private String buildEchoMessage(EchoInput input) {
        return switch (input.prefix()) {
            case null, "" -> input.message();
            default -> "%s: %s".formatted(input.prefix(), input.message());
        };
    }
}

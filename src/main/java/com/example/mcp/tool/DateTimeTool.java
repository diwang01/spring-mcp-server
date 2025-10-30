package com.example.mcp.tool;

import org.springframework.ai.mcp.spec.McpSchema;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;

/**
 * MCP tool for retrieving current date/time information.
 * Demonstrates Java 21 pattern matching and modern date/time handling.
 */
@Component
public class DateTimeTool {

    private static final DateTimeFormatter DEFAULT_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @McpSchema.Tool(
        name = "get_datetime",
        description = "Returns current date and time with optional timezone"
    )
    public record DateTimeInput(
        @McpSchema.ToolParam(description = "Timezone (e.g., 'UTC', 'America/New_York')", required = false)
        String timezone,
        
        @McpSchema.ToolParam(description = "Date format pattern", required = false)
        String format
    ) {}

    /**
     * Retrieves current date/time with error handling using functional patterns.
     */
    public Map<String, Object> execute(DateTimeInput input) {
        try {
            ZoneId zone = parseZoneId(input.timezone());
            DateTimeFormatter formatter = parseFormatter(input.format());
            LocalDateTime now = LocalDateTime.now(zone);
            
            return Map.of(
                "content", now.format(formatter),
                "timezone", zone.getId(),
                "isError", false
            );
        } catch (Exception e) {
            return Map.of(
                "content", "Error: " + e.getMessage(),
                "isError", true
            );
        }
    }

    private ZoneId parseZoneId(String timezone) {
        return Optional.ofNullable(timezone)
                .filter(tz -> !tz.isBlank())
                .map(ZoneId::of)
                .orElse(ZoneId.systemDefault());
    }

    private DateTimeFormatter parseFormatter(String format) {
        return Optional.ofNullable(format)
                .filter(f -> !f.isBlank())
                .map(DateTimeFormatter::ofPattern)
                .orElse(DEFAULT_FORMATTER);
    }
}

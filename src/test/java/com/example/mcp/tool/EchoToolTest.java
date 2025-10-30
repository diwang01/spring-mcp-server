package com.example.mcp.tool;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for EchoTool demonstrating modern testing practices.
 */
class EchoToolTest {

    private final EchoTool echoTool = new EchoTool();

    @Test
    void shouldEchoMessageWithoutPrefix() {
        // Given
        var input = new EchoTool.EchoInput("Hello World", null);

        // When
        Map<String, Object> result = echoTool.execute(input);

        // Then
        assertThat(result)
                .containsEntry("content", "Hello World")
                .containsEntry("isError", false);
    }

    @ParameterizedTest
    @CsvSource({
        "INFO, Test Message, 'INFO: Test Message'",
        "ERROR, Failure, 'ERROR: Failure'",
        "DEBUG, Debug Info, 'DEBUG: Debug Info'"
    })
    void shouldEchoMessageWithPrefix(String prefix, String message, String expected) {
        // Given
        var input = new EchoTool.EchoInput(message, prefix);

        // When
        Map<String, Object> result = echoTool.execute(input);

        // Then
        assertThat(result).containsEntry("content", expected);
    }

    @ParameterizedTest
    @NullSource
    void shouldHandleEmptyPrefix(String prefix) {
        // Given
        var input = new EchoTool.EchoInput("Test", prefix);

        // When
        Map<String, Object> result = echoTool.execute(input);

        // Then
        assertThat(result).containsEntry("content", "Test");
    }
}

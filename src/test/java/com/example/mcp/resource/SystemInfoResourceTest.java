package com.example.mcp.resource;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for SystemInfoResource.
 */
class SystemInfoResourceTest {

    private final SystemInfoResource resource = new SystemInfoResource();

    @Test
    void shouldProvideSystemInfo() {
        // When
        Map<String, Object> info = resource.getSystemInfo();

        // Then
        assertThat(info)
                .containsKeys("java", "runtime", "memory")
                .extractingByKey("java")
                .isInstanceOf(SystemInfoResource.JavaInfo.class);
    }

    @Test
    void shouldFormatJavaInfo() {
        // Given
        var javaInfo = new SystemInfoResource.JavaInfo("21", "Oracle", "HotSpot");

        // When
        String formatted = resource.formatSystemInfo(javaInfo);

        // Then
        assertThat(formatted).contains("21", "Oracle", "HotSpot");
    }

    @Test
    void shouldFormatAllSystemInfoTypes() {
        // Given
        var javaInfo = new SystemInfoResource.JavaInfo("21", "Oracle", "HotSpot");
        var runtimeInfo = new SystemInfoResource.RuntimeInfo(8, "Mac OS X", "14.0");
        var memoryInfo = new SystemInfoResource.MemoryInfo(1024L, 512L, 2048L);

        // When & Then
        assertThat(resource.formatSystemInfo(javaInfo)).isNotBlank();
        assertThat(resource.formatSystemInfo(runtimeInfo)).isNotBlank();
        assertThat(resource.formatSystemInfo(memoryInfo)).isNotBlank();
    }
}

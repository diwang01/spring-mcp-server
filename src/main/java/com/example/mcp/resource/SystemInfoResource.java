package com.example.mcp.resource;

import org.springframework.ai.mcp.spec.McpSchema;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * MCP resource providing system information.
 * Demonstrates resource pattern with sealed classes for type safety.
 */
@Component
public class SystemInfoResource {

    /**
     * Sealed interface for different types of system information.
     * Provides compile-time exhaustiveness checking.
     */
    public sealed interface SystemInfo permits JavaInfo, RuntimeInfo, MemoryInfo {}

    public record JavaInfo(
        String version,
        String vendor,
        String vmName
    ) implements SystemInfo {}

    public record RuntimeInfo(
        int availableProcessors,
        String osName,
        String osVersion
    ) implements SystemInfo {}

    public record MemoryInfo(
        long totalMemory,
        long freeMemory,
        long maxMemory
    ) implements SystemInfo {}

    @McpSchema.Resource(
        uri = "system://info",
        name = "System Information",
        description = "Provides JVM and system runtime information"
    )
    public Map<String, Object> getSystemInfo() {
        return Map.of(
            "java", getJavaInfo(),
            "runtime", getRuntimeInfo(),
            "memory", getMemoryInfo()
        );
    }

    private JavaInfo getJavaInfo() {
        return new JavaInfo(
            System.getProperty("java.version"),
            System.getProperty("java.vendor"),
            System.getProperty("java.vm.name")
        );
    }

    private RuntimeInfo getRuntimeInfo() {
        Runtime runtime = Runtime.getRuntime();
        return new RuntimeInfo(
            runtime.availableProcessors(),
            System.getProperty("os.name"),
            System.getProperty("os.version")
        );
    }

    private MemoryInfo getMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();
        return new MemoryInfo(
            runtime.totalMemory(),
            runtime.freeMemory(),
            runtime.maxMemory()
        );
    }

    /**
     * Pattern matching example for processing system info.
     */
    public String formatSystemInfo(SystemInfo info) {
        return switch (info) {
            case JavaInfo java -> 
                "Java %s by %s (%s)".formatted(java.version(), java.vendor(), java.vmName());
            case RuntimeInfo rt -> 
                "OS: %s %s, Processors: %d".formatted(rt.osName(), rt.osVersion(), rt.availableProcessors());
            case MemoryInfo mem -> 
                "Memory: %d MB total, %d MB free, %d MB max"
                    .formatted(mem.totalMemory() / 1024 / 1024, 
                              mem.freeMemory() / 1024 / 1024,
                              mem.maxMemory() / 1024 / 1024);
        };
    }
}

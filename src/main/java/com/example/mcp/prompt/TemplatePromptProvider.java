package com.example.mcp.prompt;

import org.springframework.ai.mcp.spec.McpSchema;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * MCP prompt template provider.
 * Demonstrates functional composition and immutable design patterns.
 */
@Component
public class TemplatePromptProvider {

    /**
     * Immutable prompt template using Java record.
     */
    public record PromptTemplate(
        String name,
        String description,
        List<PromptArgument> arguments,
        String template
    ) {
        public PromptTemplate {
            // Compact constructor with validation
            arguments = List.copyOf(arguments); // Ensure immutability
            if (template == null || template.isBlank()) {
                throw new IllegalArgumentException("Template cannot be empty");
            }
        }

        public String render(Map<String, String> values) {
            String result = template;
            for (PromptArgument arg : arguments) {
                String value = Optional.ofNullable(values.get(arg.name()))
                        .orElse(arg.defaultValue().orElse(""));
                result = result.replace("{{" + arg.name() + "}}", value);
            }
            return result;
        }
    }

    public record PromptArgument(
        String name,
        String description,
        boolean required,
        Optional<String> defaultValue
    ) {}

    @McpSchema.Prompt(
        name = "code_review",
        description = "Template for code review prompts"
    )
    public PromptTemplate codeReviewTemplate() {
        return new PromptTemplate(
            "code_review",
            "Generates a code review prompt",
            List.of(
                new PromptArgument("language", "Programming language", true, Optional.empty()),
                new PromptArgument("code", "Code to review", true, Optional.empty()),
                new PromptArgument("focus", "Review focus area", false, Optional.of("general"))
            ),
            """
            Please review the following {{language}} code with focus on {{focus}}:
            
            ```{{language}}
            {{code}}
            ```
            
            Provide feedback on:
            1. Code quality and best practices
            2. Potential bugs or issues
            3. Performance considerations
            4. Suggestions for improvement
            """
        );
    }

    @McpSchema.Prompt(
        name = "explain_code",
        description = "Template for code explanation prompts"
    )
    public PromptTemplate explainCodeTemplate() {
        return new PromptTemplate(
            "explain_code",
            "Generates a code explanation prompt",
            List.of(
                new PromptArgument("language", "Programming language", true, Optional.empty()),
                new PromptArgument("code", "Code to explain", true, Optional.empty()),
                new PromptArgument("audience", "Target audience", false, Optional.of("intermediate"))
            ),
            """
            Explain the following {{language}} code for a {{audience}} level developer:
            
            ```{{language}}
            {{code}}
            ```
            
            Include:
            1. High-level overview
            2. Key concepts and patterns used
            3. Step-by-step breakdown
            4. Practical use cases
            """
        );
    }
}

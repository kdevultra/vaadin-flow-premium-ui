# Contributing to `vaadin-flow-premium-ui`

Thank you for your interest in contributing to `vaadin-flow-premium-ui`! This plugin provides specialized skills for AI coding assistants (such as Google Antigravity) to generate modern, React-level UI designs using pure Vaadin Flow (Java + CSS).

---

## Table of Contents

1. [Code Style Guidelines](#code-style-guidelines)
2. [Adding a New Skill](#adding-a-new-skill)
3. [Adding Examples to Existing Skills](#adding-examples-to-existing-skills)
4. [Testing Skills Locally](#testing-skills-locally)
5. [Pull Request Process](#pull-request-process)
6. [Reporting Issues](#reporting-issues)

---

## Code Style Guidelines

All code examples within skills must adhere to strict quality standards to ensure generated code remains maintainable, scalable, and modern:

### 1. Java Code
- **CSS Classes over Inline Styling**: NEVER use `element.getStyle().set("...", "...")` or `addClassNames(...)` inline utilities for custom layout/styling. Always assign clean, semantic CSS class names using `addClassName("my-class")` or `addClassNames("my-class-1", "my-class-2")`.
- **Pure Java + CSS Architecture**: Java handles layout structure, components, and event bindings. CSS handles visual presentation, colors, elevation, transitions, and typography.
- **Vaadin 24+ Standards**: Use modern Vaadin Flow component APIs (e.g., `Main`, `Header`, `Nav`, `Section`, `SideNav`, `Grid`, `Dialog`, `Avatar`).

### 2. CSS Styling
- **Lumo CSS Custom Properties**: All CSS rules MUST leverage Lumo design system CSS variables for colors, typography, sizing, spacing, border-radius, and shadows.
  - Colors: `var(--lumo-primary-color)`, `var(--lumo-base-color)`, `var(--lumo-body-text-color)`, `var(--lumo-contrast-5pct)`
  - Spacing & Sizing: `var(--lumo-space-m)`, `var(--lumo-space-l)`, `var(--lumo-size-m)`
  - Typography: `var(--lumo-font-size-m)`, `var(--lumo-font-family)`
  - Border Radius & Elevation: `var(--lumo-border-radius-m)`, `var(--lumo-box-shadow-s)`
- **Dark Mode Compatibility**: Rely on standard Lumo CSS variables so themes adapt seamlessly between light and dark modes.

---

## Adding a New Skill

Skills live inside the `skills/` directory of the plugin repository.

### Directory Structure
```
skills/
└── vaadin-my-new-skill/
    ├── SKILL.md
    ├── examples/
    │   └── MyComponentExample.java
    └── resources/
        └── style.css
```

### `SKILL.md` Frontmatter Format
Every skill must start with a valid YAML frontmatter header inside `SKILL.md`:

```markdown
---
name: vaadin-my-new-skill
description: Concise description of when to activate this skill and what patterns it covers.
---

# Skill Title

Detailed instructions, best practices, and code patterns for the AI agent...
```

---

## Adding Examples to Existing Skills

When adding code examples to an existing skill:
1. Place Java source files in the skill's `examples/` subfolder.
2. Ensure Java code imports standard Vaadin Flow packages (`com.vaadin.flow.component.*`).
3. Accompany Java files with corresponding CSS files in `resources/` or reference Lumo utility classes.
4. Update `SKILL.md` to reference the new examples with clear explanations of when to apply the pattern.

---

## Testing Skills Locally

To verify a skill locally using Google Antigravity or compatible agentic platforms:

1. **Copy or Symlink Plugin to Global Config**:
   Copy the plugin repository into your local global plugins directory:
   - **Windows**: `%USERPROFILE%\.gemini\config\plugins\vaadin-flow-premium-ui`
   - **macOS / Linux**: `~/.gemini/config/plugins/vaadin-flow-premium-ui`

2. **Start a New Conversation**:
   Open a new session or workspace in Antigravity so global plugins are re-indexed.

3. **Verify Activation Trigger**:
   Prompt the agent with keywords specified in your `SKILL.md` description (e.g., *"Create a modern Vaadin dashboard with glassmorphism"*). Ensure the agent activates the skill and produces compliant Java and CSS code.

---

## Pull Request Process

1. Fork the repository and create a feature branch (`git checkout -b feature/my-new-skill`).
2. Implement your changes adhering to [Code Style Guidelines](#code-style-guidelines).
3. Test your skill locally as described in [Testing Skills Locally](#testing-skills-locally).
4. Commit your changes with clear, descriptive commit messages.
5. Open a Pull Request against `main`.
   - Include a detailed description of the skill or feature added.
   - If the PR introduces visual components or UI patterns, include **before/after screenshots** or visual previews.

---

## Reporting Issues

If you encounter bugs in generated code or wish to request new skills/patterns:
- Search existing issues before submitting.
- Use the appropriate template:
  - [Bug Report](.github/ISSUE_TEMPLATE/bug_report.md)
  - [Feature Request](.github/ISSUE_TEMPLATE/feature_request.md)

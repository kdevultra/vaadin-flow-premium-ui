---
name: vaadin-premium-patterns
description: >-
  Complete, production-ready UI recipes for Vaadin Flow. Includes Admin Dashboard,
  Glass Login, Modern Settings, Chat Interface, and User Profile patterns.
  Each pattern includes Java + CSS with dark mode and responsive support.
  Use when building full views, pages, or complex UI compositions.
---

# Vaadin Premium Patterns

This skill provides complete, production-ready UI recipes for Vaadin Flow applications. Use these patterns when building full views, pages, or complex UI compositions that require a high degree of polish, responsiveness, and aesthetic appeal.

## Trigger Keywords
- "admin dashboard" or "dashboard layout"
- "glass login", "login page", or "glassmorphism"
- "modern settings", "settings page", or "preferences view"
- "chat interface", "messaging view", or "chat UI"
- "user profile", "profile page", or "account view"

## Quality Requirements
When implementing or adapting these patterns, you **MUST** adhere to the following quality standards:
1.  **Complete Implementation:** Every pattern must consist of a Java class AND a companion CSS file. A pattern without CSS is incomplete.
2.  **Theme Variables:** All colors, spacing, and sizing must use Lumo variables (e.g., `var(--lumo-primary-color)`) or custom palette variables from the vaadin-design-system. **NO HARDCODED COLORS.**
3.  **Responsiveness:** All layouts must be responsive (mobile-first) using CSS grid/flexbox and media queries.
4.  **Dark Mode:** Every pattern must include robust dark mode compatibility using the `[theme~="dark"]` selector in CSS.
5.  **Interactivity:** Include hover transitions and focus states on all interactive elements (buttons, cards, links).
6.  **Accessibility:** Ensure proper contrast, ARIA labels where necessary, and focus management.

## Pattern Index

### 1. Admin Dashboard
-   **Trigger:** "admin dashboard", "dashboard"
-   **Description:** A comprehensive analytics dashboard featuring a statistics overview, a main chart area, and a recent activity data grid.
-   **Visuals:** Top toolbar with actions, four responsive stat cards with trend indicators, a prominent chart placeholder, and a detailed data grid with status badges.
-   **When to use:** For main application entry points, analytics overviews, or management consoles.
-   **References:** `examples/AdminDashboard.java`, `examples/admin-dashboard.css`

### 2. Glass Login
-   **Trigger:** "glass login", "login page"
-   **Description:** A visually striking login screen utilizing a glassmorphism aesthetic over an animated gradient background.
-   **Visuals:** Full-viewport animated gradient, centered semi-transparent card (`backdrop-filter: blur`), elegant typography, and modern form elements.
-   **When to use:** For authentication screens where a premium first impression is desired.
-   **References:** `examples/GlassLoginView.java`, `examples/glass-login.css`

### 3. Modern Settings
-   **Trigger:** "modern settings", "settings page"
-   **Description:** A structured, tabbed settings interface for managing user preferences and application configuration.
-   **Visuals:** Tabbed navigation (Profile, Notifications, Security), avatar upload area, toggle switches with descriptions, and structured layout sections.
-   **When to use:** For user account settings, application configuration, or complex preference panels.
-   **References:** `examples/ModernSettingsView.java`, `examples/modern-settings.css`

### 4. Chat Interface
-   **Trigger:** "chat interface", "messaging"
-   **Description:** A real-time messaging interface with sent/received message bubbles and a sticky input area.
-   **Visuals:** Full-height layout, header with status, scrollable message history, distinct styling for sent vs. received messages, animated typing indicator, and bottom input bar.
-   **When to use:** For in-app messaging, support chats, or collaboration features.
-   **References:** `examples/ChatInterface.java`, `examples/chat-interface.css`

### 5. User Profile
-   **Trigger:** "user profile", "profile page"
-   **Description:** A rich user profile view highlighting user identity, statistics, and recent activity.
-   **Visuals:** Gradient cover image, overlapping circular avatar, key statistics row, bio section, and an activity feed list.
-   **When to use:** For social applications, user directories, or personalized account overviews.
-   **References:** `examples/UserProfileView.java`, `examples/user-profile.css`

## Critical Rules
> [!IMPORTANT]
> - RULE: Every pattern MUST include both Java AND CSS. A pattern without CSS is INCOMPLETE.
> - RULE: Every pattern MUST use Lumo variables. No hardcoded colors.
> - RULE: Every pattern MUST be responsive (mobile-first).
> - RULE: Every pattern MUST include dark mode compatibility.
> - RULE: Every pattern MUST have transitions on interactive elements.
> - RULE: Adapt patterns to the user's requirements. These are STARTING POINTS, not rigid templates.

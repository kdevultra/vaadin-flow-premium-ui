---
name: vaadin-design-system
description: >-
  Foundation skill for Vaadin Flow premium UI development. MANDATORY for ALL Vaadin Flow tasks.
  Establishes design tokens, Lumo theme customization, typography, color palettes, dark mode,
  and styling best practices. Activate FIRST before any other Vaadin skill.
---

# Vaadin Flow Design System Foundation

This skill provides the architectural foundation for building premium user interfaces with Vaadin Flow. It covers the setup and advanced customization of the Lumo design system, which is critical for creating visually stunning and modern web applications.

## Theme Setup

Vaadin applications use a specific directory structure for custom themes. The theme directory must be located in `frontend/themes/{app-name}/`.

### Directory Structure
```
frontend/
└── themes/
    └── {app-name}/
        ├── components/           # Component-specific CSS overrides
        │   ├── vaadin-button.css
        │   └── vaadin-text-field.css
        ├── document.css          # Global document styles (fonts, body)
        ├── styles.css            # Main entry point (Lumo variables, global utility classes)
        └── theme.json            # Optional theme configuration
```

### Applying the Theme in Java
The theme must be applied to the application via the `@Theme` annotation on the `AppShellConfigurator` implementing class (usually `Application.java` or `AppShell.java`).

```java
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Theme("my-premium-app") // MUST match the folder name in frontend/themes/
public class Application implements AppShellConfigurator {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### How Theme Files Are Loaded
- `styles.css` is loaded automatically. This is where you put your Lumo variable overrides in the `html` selector.
- `document.css` is meant for `@import` statements (like Google Fonts) and global selectors like `body`. It is loaded automatically if it exists.
- Files inside `components/` are automatically applied to the corresponding Vaadin components. For example, `components/vaadin-button.css` will style all `<vaadin-button>` elements.

## Design Tokens — Lumo CSS Variable Overrides

Lumo uses CSS Custom Properties (variables) extensively. Overriding these variables is the primary way to customize the look and feel. Always override them inside the `html` selector in `styles.css`.

### Example `styles.css`

```css
html {
    /* 1. Typography */
    --lumo-font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
    
    /* 2. Colors - Primary */
    --lumo-primary-color: hsl(220, 90%, 55%);
    --lumo-primary-text-color: hsl(220, 90%, 45%);
    --lumo-primary-color-50pct: hsla(220, 90%, 55%, 0.5);
    --lumo-primary-color-10pct: hsla(220, 90%, 55%, 0.1);

    /* 3. Colors - Semantic */
    --lumo-error-color: hsl(350, 80%, 50%);
    --lumo-success-color: hsl(140, 70%, 45%);
    --lumo-warning-color: hsl(40, 90%, 50%);

    /* 4. Base & Contrast (for Light Mode) */
    --lumo-base-color: #ffffff;
    --lumo-tint-5pct: hsla(0, 0%, 100%, 0.05);
    /* ... */
    
    /* 5. Border Radius */
    --lumo-border-radius-s: 0.25rem;
    --lumo-border-radius-m: 0.5rem;
    --lumo-border-radius-l: 1rem;

    /* 6. Shadows */
    --lumo-box-shadow-s: 0 1px 3px rgba(0, 0, 0, 0.1);
    --lumo-box-shadow-m: 0 4px 6px rgba(0, 0, 0, 0.05);
    --lumo-box-shadow-l: 0 10px 15px rgba(0, 0, 0, 0.05);
}
```

## Google Fonts Integration

Premium UIs require modern typography. Browser default fonts are UNACCEPTABLE.

### 1. Import the Font in `document.css`

```css
/* frontend/themes/{app-name}/document.css */
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap');

body {
    font-family: 'Inter', sans-serif;
    background-color: var(--lumo-contrast-5pct); /* Soft background */
}
```

### 2. Override Lumo Font Family in `styles.css`

```css
/* frontend/themes/{app-name}/styles.css */
html {
    --lumo-font-family: 'Inter', -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif, "Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol";
}
```

### Recommended Fonts
- **Inter**: Professional, clean, highly readable (great for dashboards).
- **Plus Jakarta Sans**: Modern, slightly wider, premium feel.
- **DM Sans**: Geometric, clean, modern SaaS look.
- **Outfit**: Tech-focused, distinctive.

## Custom Color Palette Generation

Instead of hardcoding colors, use a systematic HSL-based approach to generate a complete color scale (50-900) from a single base hue.

### Implementation Pattern (`styles.css`)

```css
html {
    /* Define the core palette */
    --app-primary-50: hsl(220, 90%, 97%);
    --app-primary-100: hsl(220, 85%, 93%);
    --app-primary-200: hsl(220, 80%, 85%);
    --app-primary-300: hsl(220, 75%, 75%);
    --app-primary-400: hsl(220, 70%, 65%);
    --app-primary-500: hsl(220, 85%, 55%); /* Core Primary */
    --app-primary-600: hsl(220, 85%, 45%);
    --app-primary-700: hsl(220, 85%, 35%);
    --app-primary-800: hsl(220, 85%, 25%);
    --app-primary-900: hsl(220, 90%, 15%);

    /* Map palette to Lumo variables */
    --lumo-primary-color: var(--app-primary-500);
    --lumo-primary-text-color: var(--app-primary-600);
    
    /* Lumo uses 10pct and 50pct for states like hover and focus */
    --lumo-primary-color-50pct: hsla(220, 85%, 55%, 0.5);
    --lumo-primary-color-10pct: hsla(220, 85%, 55%, 0.1);
}
```

*See `references/color-palettes.md` for complete, ready-to-use palettes.*

## Dark Mode

Dark mode must be explicitly defined using the `[theme~="dark"]` selector.

### 1. Defining Dark Mode Overrides in `styles.css`

```css
/* Light mode defaults are in html { ... } */

/* Dark mode overrides */
html[theme~="dark"] {
    /* Base and Contrast */
    --lumo-base-color: #1a1e23;
    --lumo-contrast: #ffffff;
    
    /* Map to darker palette values for text, lighter for accents */
    --lumo-primary-color: var(--app-primary-400);
    --lumo-primary-text-color: var(--app-primary-300);
    
    --lumo-primary-color-50pct: hsla(220, 70%, 65%, 0.5);
    --lumo-primary-color-10pct: hsla(220, 70%, 65%, 0.1);
    
    /* Semantic colors usually need brightening in dark mode */
    --lumo-error-color: hsl(350, 80%, 60%);
    --lumo-success-color: hsl(140, 70%, 55%);
    --lumo-warning-color: hsl(40, 90%, 60%);
}
```

### 2. Auto-Detection via Media Query

To automatically apply dark mode based on OS preferences:

```css
@media (prefers-color-scheme: dark) {
    html:not([theme~="light"]) {
        /* Copy the contents of html[theme~="dark"] here */
        --lumo-base-color: #1a1e23;
        --lumo-primary-color: var(--app-primary-400);
        /* ... */
    }
}
```

### 3. Java-Side Dark Mode Toggle

To provide a toggle switch in the UI:

```java
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.dom.ThemeList;

public class ThemeToggle extends Button {
    public ThemeToggle() {
        setText("Toggle Dark Mode");
        addClickListener(e -> {
            ThemeList themeList = UI.getCurrent().getElement().getThemeList();
            if (themeList.contains("dark")) {
                themeList.remove("dark");
                themeList.add("light"); // Explicitly set light to override OS pref
            } else {
                themeList.remove("light");
                themeList.add("dark");
            }
        });
    }
}
```

### 4. Component-Level Scoping
You can force a specific layout or component to always be dark:
```java
Div darkSection = new Div();
darkSection.getElement().getThemeList().add("dark");
```

## LumoUtility Classes (Java-side)

Vaadin provides utility classes similar to Tailwind CSS, accessible via Java code. This is the PREFERRED way to handle layout and spacing.

### Usage Example
```java
import com.vaadin.flow.theme.lumo.LumoUtility;

HorizontalLayout header = new HorizontalLayout();
header.addClassNames(
    LumoUtility.Display.FLEX,
    LumoUtility.AlignItems.CENTER,
    LumoUtility.JustifyContent.BETWEEN,
    LumoUtility.Padding.Vertical.MEDIUM,
    LumoUtility.Padding.Horizontal.LARGE,
    LumoUtility.Background.BASE,
    LumoUtility.BoxShadow.SMALL
);
```

### Key Categories
- **Display**: `FLEX`, `GRID`, `HIDDEN`, `BLOCK`
- **FlexDirection**: `ROW`, `COLUMN`, `ROW_REVERSE`
- **JustifyContent**: `START`, `CENTER`, `END`, `BETWEEN`, `AROUND`
- **AlignItems**: `START`, `CENTER`, `END`, `BASELINE`, `STRETCH`
- **Gap**: `XSMALL`, `SMALL`, `MEDIUM`, `LARGE`, `XLARGE`
- **Padding / Margin**: `SMALL`, `MEDIUM`, `LARGE` (and directional like `Top.SMALL`, `Horizontal.MEDIUM`)
- **FontSize**: `XXSMALL` to `XXXLARGE`
- **FontWeight**: `NORMAL`, `MEDIUM`, `SEMIBOLD`, `BOLD`
- **TextColor**: `PRIMARY`, `SECONDARY`, `TERTIARY`, `ERROR`, `SUCCESS`
- **Background**: `BASE`, `CONTRAST_5`, `PRIMARY_10`
- **BorderRadius**: `SMALL`, `MEDIUM`, `LARGE`, `50PCT` (circle)
- **BoxShadow**: `XSMALL`, `SMALL`, `MEDIUM`, `LARGE`

## RULES

```text
RULE: NEVER use component.getStyle().set() for styling. ALWAYS use CSS classes.
RULE: NEVER use hardcoded hex/rgb colors in Java or CSS. ALWAYS use Lumo variables or custom HSL-based CSS variables.
RULE: ALWAYS include Google Fonts. Browser default fonts are UNACCEPTABLE for premium UIs.
RULE: ALWAYS structure theme directory correctly: frontend/themes/{app-name}/styles.css + components/ + document.css
RULE: ALWAYS provide dark mode support. At minimum, define dark mode color overrides.
RULE: NEVER override Lumo variables with !important. If specificity is needed, increase selector specificity.
RULE: ALWAYS use --lumo-space-* for spacing. NEVER use pixel values for margins, padding, or gaps.
RULE: Component CSS files go in frontend/themes/{app-name}/components/vaadin-{component}.css
```

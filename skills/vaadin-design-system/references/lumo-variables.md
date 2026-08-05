# Lumo CSS Variables Reference

This is an exhaustive reference table of all core Lumo CSS variables. Use these to maintain consistency with the Lumo Design System.

## Color Variables

| Variable | Light Default | Dark Default | Description |
| :--- | :--- | :--- | :--- |
| **Primary** | | | |
| `--lumo-primary-color` | `hsl(214, 90%, 52%)` | `hsl(214, 90%, 58%)` | Main accent color (buttons, highlights) |
| `--lumo-primary-text-color` | `hsl(214, 90%, 43%)` | `hsl(214, 90%, 68%)` | Primary color for text to ensure contrast |
| `--lumo-primary-color-50pct`| `hsla(214, 90%, 52%, 0.5)`| `hsla(214, 90%, 58%, 0.5)`| Semi-transparent primary (active states) |
| `--lumo-primary-color-10pct`| `hsla(214, 90%, 52%, 0.1)`| `hsla(214, 90%, 58%, 0.1)`| Subtle primary background (hover/focus) |
| **Error** | | | |
| `--lumo-error-color` | `hsl(3, 100%, 61%)` | `hsl(3, 100%, 67%)` | Error states, destructive actions |
| `--lumo-error-text-color` | `hsl(3, 92%, 53%)` | `hsl(3, 100%, 73%)` | Error text |
| `--lumo-error-color-50pct` | `hsla(3, 100%, 61%, 0.5)`| `hsla(3, 100%, 67%, 0.5)`| Error active state |
| `--lumo-error-color-10pct` | `hsla(3, 100%, 61%, 0.1)`| `hsla(3, 100%, 67%, 0.1)`| Error background |
| **Success** | | | |
| `--lumo-success-color` | `hsl(145, 72%, 47%)` | `hsl(145, 65%, 42%)` | Success states |
| `--lumo-success-text-color` | `hsl(145, 85%, 34%)` | `hsl(145, 85%, 47%)` | Success text |
| `--lumo-success-color-50pct`| `hsla(145, 72%, 47%, 0.5)`| `hsla(145, 65%, 42%, 0.5)`| Success active state |
| `--lumo-success-color-10pct`| `hsla(145, 72%, 47%, 0.1)`| `hsla(145, 65%, 42%, 0.1)`| Success background |
| **Warning** | | | |
| `--lumo-warning-color` | `hsl(40, 100%, 50%)` | `hsl(40, 100%, 50%)` | Warning states |
| **Contrast (Grayscale for Text/Borders)** | | | |
| `--lumo-contrast` | `hsl(214, 35%, 15%)` | `hsl(214, 35%, 15%)` | Main text color (almost black in light) |
| `--lumo-contrast-90pct` | `hsla(214, 40%, 16%, 0.9)`| `hsla(214, 40%, 16%, 0.9)`| Slightly lighter text |
| `--lumo-contrast-80pct` | `hsla(214, 42%, 18%, 0.8)`| `hsla(214, 42%, 18%, 0.8)`| Secondary text |
| `--lumo-contrast-70pct` | `hsla(214, 47%, 21%, 0.7)`| `hsla(214, 47%, 21%, 0.7)`| Tertiary text, icons |
| `--lumo-contrast-60pct` | `hsla(214, 50%, 22%, 0.6)`| `hsla(214, 50%, 22%, 0.6)`| Disabled text |
| `--lumo-contrast-50pct` | `hsla(214, 53%, 23%, 0.5)`| `hsla(214, 53%, 23%, 0.5)`| Subdued icons, borders |
| `--lumo-contrast-40pct` | `hsla(214, 57%, 24%, 0.4)`| `hsla(214, 57%, 24%, 0.4)`| Borders |
| `--lumo-contrast-30pct` | `hsla(214, 61%, 25%, 0.3)`| `hsla(214, 61%, 25%, 0.3)`| Subtle borders |
| `--lumo-contrast-20pct` | `hsla(214, 69%, 27%, 0.2)`| `hsla(214, 69%, 27%, 0.2)`| Hover states, dividers |
| `--lumo-contrast-10pct` | `hsla(214, 87%, 30%, 0.1)`| `hsla(214, 87%, 30%, 0.1)`| Focus rings, light backgrounds |
| `--lumo-contrast-5pct` | `hsla(214, 100%, 34%, 0.05)`| `hsla(214, 100%, 34%, 0.05)`| App background, very light shades |
| **Base (Backgrounds)** | | | |
| `--lumo-base-color` | `#ffffff` | `#1a1e23` | Main background color (panels, cards) |
| **Tint & Shade** | | | |
| `--lumo-tint-*` | `hsla(0, 0%, 100%, %)`| `hsla(0, 0%, 100%, %)`| Lightening overlays (5pct to 90pct) |
| `--lumo-shade-*` | `hsla(0, 0%, 0%, %)` | `hsla(0, 0%, 0%, %)` | Darkening overlays (5pct to 90pct) |

## Typography Variables

| Variable | Default Value | Description |
| :--- | :--- | :--- |
| `--lumo-font-family` | `-apple-system, BlinkMacSystemFont, "Roboto", ...` | The font family used globally |
| `--lumo-font-size-xxxs`| `0.75rem` | Extra extra extra small |
| `--lumo-font-size-xxs` | `0.8125rem` | Extra extra small |
| `--lumo-font-size-xs` | `0.875rem` | Extra small (labels, captions) |
| `--lumo-font-size-s` | `0.9375rem` | Small (secondary text) |
| `--lumo-font-size-m` | `1rem` | Medium (base text size) |
| `--lumo-font-size-l` | `1.125rem` | Large (subheaders) |
| `--lumo-font-size-xl` | `1.375rem` | Extra large (h3) |
| `--lumo-font-size-xxl` | `1.75rem` | Extra extra large (h2) |
| `--lumo-font-size-xxxl`| `2.5rem` | Extra extra extra large (h1) |
| `--lumo-line-height-xs`| `1.25` | Dense line height |
| `--lumo-line-height-s` | `1.375` | Small line height |
| `--lumo-line-height-m` | `1.625` | Normal line height |
| `--lumo-line-height-l` | `1.875` | Loose line height |
| `--lumo-line-height-xl`| `2` | Very loose line height |

## Spacing Variables

Used for margins, paddings, and gaps. Never use pixel values; always use these variables.

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-space-xs` | `0.25rem` (4px) | Very tight spacing |
| `--lumo-space-s` | `0.5rem` (8px) | Tight spacing |
| `--lumo-space-m` | `1rem` (16px) | Default spacing |
| `--lumo-space-l` | `1.5rem` (24px) | Loose spacing |
| `--lumo-space-xl` | `2.5rem` (40px) | Very loose spacing |

## Sizing Variables

Used for component height and width (e.g., buttons, text fields).

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-size-xs` | `1.5rem` (24px) | Extra small components |
| `--lumo-size-s` | `1.875rem` (30px)| Small components |
| `--lumo-size-m` | `2.25rem` (36px) | Default components |
| `--lumo-size-l` | `2.75rem` (44px) | Large components |
| `--lumo-size-xl` | `3.5rem` (56px) | Extra large components |

## Border Radius Variables

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-border-radius-s` | `0.25em` | Subtle rounding (badges, small buttons) |
| `--lumo-border-radius-m` | `0.25em` | Default rounding (buttons, fields, cards) |
| `--lumo-border-radius-l` | `0.5em` | Large rounding (dialogs) |

## Box Shadow Variables

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-box-shadow-xs` | `0 1px 4px 0 rgba(0, 0, 0, 0.1)` | Cards, subtle elevation |
| `--lumo-box-shadow-s` | `0 2px 5px 0 rgba(0, 0, 0, 0.1)` | Hover states |
| `--lumo-box-shadow-m` | `0 3px 6px 0 rgba(0, 0, 0, 0.15)` | Dropdowns, menus |
| `--lumo-box-shadow-l` | `0 4px 8px 0 rgba(0, 0, 0, 0.2)` | Dialogs |
| `--lumo-box-shadow-xl` | `0 8px 24px 0 rgba(0, 0, 0, 0.2)` | Modals, prominent overlays |

## Icon Sizing

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-icon-size-s` | `1.25em` | Small icons (inside buttons) |
| `--lumo-icon-size-m` | `1.5em` | Default icons |
| `--lumo-icon-size-l` | `2.25em` | Large icons (hero graphics) |

## Opacity

| Variable | Default Value | Usage |
| :--- | :--- | :--- |
| `--lumo-disabled-text-opacity`| `0.5` | Disabled text rendering |

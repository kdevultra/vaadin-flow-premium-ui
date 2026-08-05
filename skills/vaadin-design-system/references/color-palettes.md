# Premium Color Palettes for Vaadin Flow

These are pre-built, premium color palettes ready to be pasted into your `styles.css`.

## HSL Palette Generation Formula
To create your own custom palette, choose a base hue (0-360) and use this lightness scale:
- 50: 97%
- 100: 93%
- 200: 85%
- 300: 75%
- 400: 65%
- 500: 55%
- 600: 45%
- 700: 35%
- 800: 25%
- 900: 15%

---

## 1. Indigo Corporate
**Vibe**: Professional, reliable, enterprise SaaS.
**Primary Hue**: 225 (Indigo/Blue)

```css
html {
    /* Indigo Primary */
    --app-primary-50: hsl(225, 90%, 97%);
    --app-primary-100: hsl(225, 85%, 93%);
    --app-primary-200: hsl(225, 80%, 85%);
    --app-primary-300: hsl(225, 75%, 75%);
    --app-primary-400: hsl(225, 70%, 65%);
    --app-primary-500: hsl(225, 85%, 55%);
    --app-primary-600: hsl(225, 85%, 45%);
    --app-primary-700: hsl(225, 85%, 35%);
    --app-primary-800: hsl(225, 85%, 25%);
    --app-primary-900: hsl(225, 90%, 15%);

    /* Lumo Overrides (Light Mode) */
    --lumo-primary-color: var(--app-primary-600);
    --lumo-primary-text-color: var(--app-primary-700);
    --lumo-primary-color-50pct: hsla(225, 85%, 45%, 0.5);
    --lumo-primary-color-10pct: var(--app-primary-50);
}

html[theme~="dark"] {
    --lumo-primary-color: var(--app-primary-400);
    --lumo-primary-text-color: var(--app-primary-300);
    --lumo-primary-color-50pct: hsla(225, 70%, 65%, 0.5);
    --lumo-primary-color-10pct: hsla(225, 70%, 65%, 0.1);
}
```

---

## 2. Emerald SaaS
**Vibe**: Fresh, modern, growth-focused SaaS product.
**Primary Hue**: 160 (Emerald/Teal)

```css
html {
    /* Emerald Primary */
    --app-primary-50: hsl(160, 90%, 97%);
    --app-primary-100: hsl(160, 85%, 93%);
    --app-primary-200: hsl(160, 80%, 85%);
    --app-primary-300: hsl(160, 75%, 75%);
    --app-primary-400: hsl(160, 70%, 65%);
    --app-primary-500: hsl(160, 85%, 45%); /* slightly darker 500 for better contrast */
    --app-primary-600: hsl(160, 85%, 38%);
    --app-primary-700: hsl(160, 85%, 30%);
    --app-primary-800: hsl(160, 85%, 22%);
    --app-primary-900: hsl(160, 90%, 15%);

    /* Lumo Overrides (Light Mode) */
    --lumo-primary-color: var(--app-primary-500);
    --lumo-primary-text-color: var(--app-primary-700);
    --lumo-primary-color-50pct: hsla(160, 85%, 45%, 0.5);
    --lumo-primary-color-10pct: var(--app-primary-50);
}

html[theme~="dark"] {
    --lumo-primary-color: var(--app-primary-400);
    --lumo-primary-text-color: var(--app-primary-300);
    --lumo-primary-color-50pct: hsla(160, 70%, 65%, 0.5);
    --lumo-primary-color-10pct: hsla(160, 70%, 65%, 0.1);
}
```

---

## 3. Amber Warm
**Vibe**: Friendly, consumer-facing, energetic.
**Primary Hue**: 35 (Amber/Orange)

```css
html {
    /* Amber Primary */
    --app-primary-50: hsl(35, 90%, 97%);
    --app-primary-100: hsl(35, 85%, 93%);
    --app-primary-200: hsl(35, 80%, 85%);
    --app-primary-300: hsl(35, 75%, 75%);
    --app-primary-400: hsl(35, 70%, 65%);
    --app-primary-500: hsl(35, 95%, 55%);
    --app-primary-600: hsl(35, 95%, 45%);
    --app-primary-700: hsl(35, 95%, 35%);
    --app-primary-800: hsl(35, 95%, 25%);
    --app-primary-900: hsl(35, 95%, 15%);

    /* Lumo Overrides (Light Mode) */
    --lumo-primary-color: var(--app-primary-600); /* Use 600 for base contrast */
    --lumo-primary-text-color: var(--app-primary-800);
    --lumo-primary-color-50pct: hsla(35, 95%, 45%, 0.5);
    --lumo-primary-color-10pct: var(--app-primary-50);
}

html[theme~="dark"] {
    --lumo-primary-color: var(--app-primary-400);
    --lumo-primary-text-color: var(--app-primary-200);
    --lumo-primary-color-50pct: hsla(35, 70%, 65%, 0.5);
    --lumo-primary-color-10pct: hsla(35, 70%, 65%, 0.1);
}
```

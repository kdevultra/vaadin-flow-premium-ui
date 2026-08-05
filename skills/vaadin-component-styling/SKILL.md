---
name: vaadin-component-styling
description: >-
  Transform stock Vaadin components into premium, modern UI elements. Covers component variants,
  ::part() shadow DOM styling, Grid cell renderers, Dialog enhancements, Form styling, Tabs,
  Notifications, and Button hierarchy. Use when Vaadin built-in components need to look premium.
---

# Vaadin Component Styling Guide

This skill provides comprehensive instructions on transforming standard Vaadin components into premium, high-quality modern UI elements. This covers everything from leveraging built-in variants to deep-styling Shadow DOM elements.

## Styling Methodology

When styling Vaadin components, follow this escalation ladder to ensure maintainability and consistency:

1. **Variants**: Use built-in component variants first (e.g., `ButtonVariant.LUMO_PRIMARY`).
2. **Lumo Variables**: Override CSS Custom Properties for theme-wide changes.
3. **Utility Classes**: Use Lumo utility classes for layout, spacing, and typography (e.g., `LumoUtility.Margin.SMALL`).
4. **Custom CSS**: Apply class names and custom CSS.
5. **`::part()`**: Use Shadow DOM part selectors for deep internal styling.

### Where to Put Component CSS

Vaadin 24+ automatically discovers component-specific CSS files when placed in the correct location and named according to a specific convention.

**Path:** `frontend/themes/{your-theme-name}/components/`
**File Naming:** `vaadin-{component-name}.css`

Examples:
- `frontend/themes/premium-app/components/vaadin-button.css`
- `frontend/themes/premium-app/components/vaadin-text-field.css`
- `frontend/themes/premium-app/components/vaadin-grid.css`

Vaadin automatically applies the styles in these files to the internal Shadow DOM of the corresponding components. No `@CssImport` or `themeFor` is needed for this auto-discovery pattern.

### Using `::part()` to Target Shadow DOM Internals

Vaadin components use Shadow DOM. You cannot style elements inside the shadow DOM with regular CSS selectors from the global scope. Instead, you must use the `::part()` pseudo-element.

```css
/* In vaadin-text-field.css */
::part(input-field) {
    background-color: var(--lumo-shade-5pct);
    border-radius: 8px;
    border: 1px solid var(--lumo-contrast-20pct);
}

::part(label) {
    font-weight: 600;
    color: var(--lumo-primary-text-color);
}
```

### When to Use `themeFor` Attribute

If you are writing CSS outside the auto-discovery folder structure (which is not recommended for component styling), you would historically use `@CssImport(value = "./styles/my-button.css", themeFor = "vaadin-button")`. With modern Vaadin and the `themes/` folder structure, rely on the auto-discovery by file name instead.

## Component Variants Reference

Always check for built-in variants before writing custom CSS.

### Button
```java
Button btn = new Button("Click Me");
btn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
```
- `LUMO_PRIMARY`: Prominent, filled button.
- `LUMO_TERTIARY`: Text-only button, transparent background.
- `LUMO_TERTIARY_INLINE`: Text-only, no padding.
- `LUMO_SMALL`: Smaller text and padding.
- `LUMO_LARGE`: Larger text and padding.
- `LUMO_ICON`: Square button for a single icon.
- `LUMO_ERROR`: Red theme for destructive actions.
- `LUMO_SUCCESS`: Green theme for successful actions.
- `LUMO_CONTRAST`: High-contrast dark theme.

### TextField/NumberField/etc
```java
TextField field = new TextField("Label");
field.addThemeVariants(TextFieldVariant.LUMO_SMALL);
```
- `LUMO_SMALL`: Compact size.
- `LUMO_ALIGN_RIGHT`: Aligns text to the right (useful for numbers).
- `LUMO_HELPER_ABOVE_FIELD`: Places helper text above the input.

### Grid
```java
Grid<Person> grid = new Grid<>(Person.class);
grid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES, GridVariant.LUMO_COMPACT);
```
- `LUMO_NO_BORDER`: Removes outer border.
- `LUMO_NO_ROW_BORDERS`: Removes horizontal borders between rows.
- `LUMO_COMPACT`: Reduces cell padding.
- `LUMO_ROW_STRIPES`: Adds alternating background colors to rows.
- `LUMO_COLUMN_BORDERS`: Adds vertical borders between columns.
- `LUMO_WRAP_CELL_CONTENT`: Allows cell text to wrap instead of truncating.

### Notification
```java
Notification notification = new Notification("Saved", 3000, Notification.Position.TOP_END);
notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
```
- **Positions**: `TOP_STRETCH`, `TOP_START`, `TOP_CENTER`, `TOP_END`, `MIDDLE`, `BOTTOM_STRETCH`, `BOTTOM_START`, `BOTTOM_CENTER`, `BOTTOM_END`.
- **Variants**: `LUMO_PRIMARY`, `LUMO_SUCCESS`, `LUMO_ERROR`, `LUMO_WARNING`, `LUMO_CONTRAST`.

### Tabs
```java
Tabs tabs = new Tabs();
tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
```
- `LUMO_SMALL`: Compact tabs.
- `LUMO_MINIMAL`: Removes the background track.
- `LUMO_HIDE_SCROLL_BUTTONS`: Hides arrows on overflowing tabs.
- `LUMO_EQUAL_WIDTH_TABS`: Forces all tabs to take equal space.
- `LUMO_CENTERED`: Centers the tabs.

## Button Hierarchy Pattern

A premium UI requires a strict visual hierarchy for actions.

### 1. Primary
For the main CTA on a page. Bold, filled, high visual weight.
```java
Button primary = new Button("Save Changes", new Icon(VaadinIcon.CHECK));
primary.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
```

### 2. Secondary
For alternative actions. Outlined, medium weight.
```java
Button secondary = new Button("Cancel");
// Vaadin doesn't have an outline variant by default, we build it:
secondary.addClassName("btn-outline");
```
```css
/* styles.css */
.btn-outline {
    background-color: transparent;
    border: 2px solid var(--lumo-primary-color);
    color: var(--lumo-primary-color);
}
.btn-outline:hover {
    background-color: var(--lumo-primary-color-10pct);
}
```

### 3. Tertiary
For minor actions. Text-only, low weight.
```java
Button tertiary = new Button("Learn More");
tertiary.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
```

### 4. Danger
For destructive actions. Red-tinted.
```java
Button danger = new Button("Delete Account");
danger.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
```

### 5. Ghost
For icon buttons or overflow menus. Transparent with hover reveal.
```java
Button ghost = new Button(new Icon(VaadinIcon.ELLIPSIS_DOTS_V));
ghost.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
ghost.addClassName("btn-ghost");
```
```css
/* styles.css */
.btn-ghost {
    color: var(--lumo-secondary-text-color);
}
.btn-ghost:hover {
    background-color: var(--lumo-contrast-10pct);
    color: var(--lumo-body-text-color);
}
```

### 6. Gradient
For hero CTAs on marketing or landing pages.
```java
Button gradient = new Button("Get Started");
gradient.addClassName("btn-gradient");
```
```css
/* styles.css */
.btn-gradient {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
    border: none;
    box-shadow: 0 4px 15px rgba(118, 75, 162, 0.4);
    transition: transform 0.2s, box-shadow 0.2s;
}
.btn-gradient:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(118, 75, 162, 0.6);
}
```

## Grid Premium Styling

Enhance Vaadin Grid from a basic table to a modern data display.

### Styling Setup

```java
grid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
grid.addClassName("premium-grid");
```

```css
/* vaadin-grid.css */
:host(.premium-grid) {
    border: 1px solid var(--lumo-contrast-10pct);
    border-radius: 12px;
    box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05);
    overflow: hidden;
}

/* Hover highlighting */
:host(.premium-grid) ::part(row):hover ::part(body-cell) {
    background-color: var(--lumo-primary-color-10pct);
    cursor: pointer;
    transition: background-color 0.2s ease;
}

/* Custom header styling */
:host(.premium-grid) ::part(header-cell) {
    background-color: var(--lumo-shade-5pct);
    font-weight: 600;
    text-transform: uppercase;
    font-size: var(--lumo-font-size-xs);
    letter-spacing: 0.05em;
    color: var(--lumo-secondary-text-color);
    padding: var(--lumo-space-m);
}
```

### Cell Renderers

Use `ComponentRenderer` for complex cells.

#### Status Badge
```java
grid.addColumn(new ComponentRenderer<>(person -> {
    Span badge = new Span(person.getStatus());
    badge.getElement().getThemeList().add("badge");
    
    switch(person.getStatus()) {
        case "Active": badge.getElement().getThemeList().add("success"); break;
        case "Pending": badge.getElement().getThemeList().add("warning"); break;
        case "Inactive": badge.getElement().getThemeList().add("error"); break;
    }
    return badge;
})).setHeader("Status");
```

#### Avatar + Name
```java
grid.addColumn(new ComponentRenderer<>(person -> {
    HorizontalLayout layout = new HorizontalLayout();
    layout.setAlignItems(FlexComponent.Alignment.CENTER);
    
    Avatar avatar = new Avatar(person.getName(), person.getPictureUrl());
    
    VerticalLayout nameLayout = new VerticalLayout();
    nameLayout.setPadding(false);
    nameLayout.setSpacing(false);
    
    Span name = new Span(person.getName());
    name.addClassNames(LumoUtility.FontWeight.BOLD, LumoUtility.TextColor.BODY);
    
    Span email = new Span(person.getEmail());
    email.addClassNames(LumoUtility.FontSize.SMALL, LumoUtility.TextColor.SECONDARY);
    
    nameLayout.add(name, email);
    layout.add(avatar, nameLayout);
    
    return layout;
})).setHeader("User");
```

#### Action Buttons
```java
grid.addColumn(new ComponentRenderer<>(person -> {
    Button editBtn = new Button(new Icon(VaadinIcon.EDIT));
    editBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
    
    Button deleteBtn = new Button(new Icon(VaadinIcon.TRASH));
    deleteBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_ERROR);
    
    return new HorizontalLayout(editBtn, deleteBtn);
})).setHeader("Actions").setAutoWidth(true).setFlexGrow(0);
```

#### Progress Bar
```java
grid.addColumn(new ComponentRenderer<>(project -> {
    ProgressBar bar = new ProgressBar(0, 100, project.getProgress());
    bar.setWidth("100px");
    return bar;
})).setHeader("Progress");
```

## Dialog Enhancements

Make dialogs feel premium with rounded corners and backdrop blur.

```java
Dialog dialog = new Dialog();
dialog.setHeaderTitle("Edit Profile");
dialog.addClassName("premium-dialog");

Button closeButton = new Button(new Icon(VaadinIcon.CLOSE), e -> dialog.close());
closeButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ICON);
dialog.getHeader().add(closeButton);

Button saveBtn = new Button("Save", e -> dialog.close());
saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
Button cancelBtn = new Button("Cancel", e -> dialog.close());
cancelBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

dialog.getFooter().add(cancelBtn, saveBtn);
```

```css
/* vaadin-dialog-overlay.css */
:host(.premium-dialog) ::part(overlay) {
    border-radius: 16px;
    box-shadow: 0 20px 40px -10px rgba(0,0,0,0.2);
    overflow: hidden;
    animation: slideUp 0.3s cubic-bezier(0.16, 1, 0.3, 1);
}

:host(.premium-dialog) ::part(backdrop) {
    backdrop-filter: blur(4px);
    background-color: rgba(15, 23, 42, 0.4);
}

:host(.premium-dialog) ::part(header) {
    border-bottom: 1px solid var(--lumo-contrast-10pct);
    padding: var(--lumo-space-l) var(--lumo-space-xl);
}

:host(.premium-dialog) ::part(title) {
    font-weight: 700;
    font-size: var(--lumo-font-size-xl);
}

:host(.premium-dialog) ::part(content) {
    padding: var(--lumo-space-xl);
}

:host(.premium-dialog) ::part(footer) {
    border-top: 1px solid var(--lumo-contrast-10pct);
    background-color: var(--lumo-shade-5pct);
    padding: var(--lumo-space-m) var(--lumo-space-xl);
}

@keyframes slideUp {
    from { opacity: 0; transform: translateY(20px) scale(0.95); }
    to { opacity: 1; transform: translateY(0) scale(1); }
}
```

## Form Premium Styling

Create sectioned, responsive forms.

```java
FormLayout formLayout = new FormLayout();
formLayout.setResponsiveSteps(
    new FormLayout.ResponsiveStep("0", 1),
    new FormLayout.ResponsiveStep("600px", 2)
);

TextField firstName = new TextField("First Name");
TextField lastName = new TextField("Last Name");
EmailField email = new EmailField("Email Address");
email.setClearButtonVisible(true);
email.setHelperText("We'll never share your email.");

// Span 2 columns for wider inputs
formLayout.setColspan(email, 2);

formLayout.add(firstName, lastName, email);
```

```css
/* vaadin-text-field.css */
/* Premium floating label vibe */
::part(input-field) {
    background-color: #f8fafc; /* light slate */
    border: 1px solid #e2e8f0;
    border-radius: 8px;
    transition: all 0.2s ease;
}

:host([focused]) ::part(input-field) {
    background-color: white;
    border-color: var(--lumo-primary-color);
    box-shadow: 0 0 0 3px var(--lumo-primary-color-50pct);
}

:host([invalid]) ::part(input-field) {
    animation: shake 0.4s cubic-bezier(.36,.07,.19,.97) both;
}

@keyframes shake {
  10%, 90% { transform: translate3d(-1px, 0, 0); }
  20%, 80% { transform: translate3d(2px, 0, 0); }
  30%, 50%, 70% { transform: translate3d(-4px, 0, 0); }
  40%, 60% { transform: translate3d(4px, 0, 0); }
}
```

## Tabs Styling

```css
/* vaadin-tabs.css */
:host(.premium-tabs) {
    box-shadow: inset 0 -2px 0 0 var(--lumo-contrast-10pct);
}

:host(.premium-tabs) ::part(tabs) {
    gap: var(--lumo-space-l);
}

/* vaadin-tab.css */
:host(.premium-tabs) {
    color: var(--lumo-secondary-text-color);
    font-weight: 500;
    transition: color 0.2s;
    padding: var(--lumo-space-m) 0;
}

:host(.premium-tabs[selected]) {
    color: var(--lumo-primary-color);
}

:host(.premium-tabs)::before,
:host(.premium-tabs)::after {
    display: none; /* Remove default lumo borders */
}

/* Animated underline */
:host(.premium-tabs[selected]) ::part(content)::after {
    content: '';
    position: absolute;
    bottom: -2px;
    left: 0;
    right: 0;
    height: 2px;
    background-color: var(--lumo-primary-color);
    border-radius: 2px 2px 0 0;
    animation: slideIn 0.3s ease-out forwards;
}
```

## Notification Styling

```java
Notification notification = new Notification();
notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
notification.setPosition(Notification.Position.TOP_END);
notification.setDuration(3000);

HorizontalLayout layout = new HorizontalLayout(
    new Icon(VaadinIcon.CHECK_CIRCLE),
    new Span("Action completed successfully")
);
layout.setAlignItems(FlexComponent.Alignment.CENTER);

notification.add(layout);
notification.open();
```

```css
/* vaadin-notification-card.css */
::part(overlay) {
    border-radius: 12px;
    box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.1), 0 8px 10px -6px rgba(0, 0, 0, 0.1);
    border: 1px solid var(--lumo-contrast-5pct);
    overflow: hidden;
}

::part(content) {
    padding: var(--lumo-space-m) var(--lumo-space-l);
    font-weight: 500;
}

:host([theme~="success"]) ::part(overlay) {
    background-color: #f0fdf4; /* Tailwind green-50 */
    border-color: #bbf7d0; /* Tailwind green-200 */
    color: #166534; /* Tailwind green-800 */
}
```

## Critical Rules

```
RULE: ALWAYS check for built-in variants BEFORE writing custom CSS. Don't reinvent what Vaadin provides.
RULE: Component CSS files MUST be in frontend/themes/{app}/components/ and named vaadin-{component}.css
RULE: Use ::part() selectors. NEVER use deprecated /deep/ or ::shadow.
RULE: Grid cell renderers MUST use ComponentRenderer with styled components via CSS classes. NEVER use inline styles.
RULE: Buttons MUST follow the visual hierarchy. Not all buttons should be primary.
RULE: Dialogs MUST have backdrop blur and rounded corners. Default sharp-corner dialogs are UNACCEPTABLE.
RULE: Forms MUST be responsive — 2 columns on desktop, 1 on mobile.
```

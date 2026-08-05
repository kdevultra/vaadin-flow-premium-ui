---
name: vaadin-layout-mastery
description: >-
  Structural excellence for Vaadin Flow. Covers CSS Grid dashboards, Flexbox component layouts,
  AppLayout with styled sidebars, responsive breakpoints, card-based designs, hero sections,
  and master-detail patterns. Use when building layouts, dashboards, or page structures.
---

# Vaadin Layout Mastery

Creating premium layouts in Vaadin Flow requires a solid understanding of both Vaadin's Java layout components and modern CSS techniques like CSS Grid and Flexbox. This skill guides you in crafting beautiful, responsive, and maintainable layouts.

## The Golden Rule

- **CSS Grid** for 2D page structure (rows AND columns).
- **Flexbox** for 1D component alignment (single axis - row or column).
- **When to use Vaadin's VerticalLayout/HorizontalLayout vs. Div with CSS classes**: Use Vaadin's layout components for simple groupings and forms. Use `Div` with custom CSS classes (especially CSS Grid) for complex application layouts, dashboards, and responsive grids. 
- **Decision tree for choosing the right layout approach**:
  1. Is it a main page layout with areas spanning columns/rows? -> CSS Grid (`Div` with CSS).
  2. Is it a simple stack of items? -> `VerticalLayout`.
  3. Is it a toolbar or row of buttons? -> `HorizontalLayout`.
  4. Is it a responsive grid of cards? -> CSS Grid with `auto-fit` (`Div` with CSS).

## AppLayout with Premium Sidebar

Using `AppLayout` as root with `RouterLayout` provides a robust foundation for your app. 

### Implementation Details
- **SideNav**: Use `SideNav` with `SideNavItem` for modern navigation.
- **Drawer Styling**: Style the drawer via `::part(drawer)` to customize the width, background, and border.
- **Navbar Styling**: Style the navbar via `::part(navbar)` with a glassmorphism effect or shadow.
- **DrawerToggle**: Include a `DrawerToggle` for mobile accessibility.
- **Responsive Navigation**: Auto-close drawer on mobile navigation.
- **Highlights**: Ensure active item highlighting is prominent.
- **Contrast**: A dark sidebar with a light content area creates a premium feel.
- **Collapsible sidebar**: Implement a wide ↔ icon-only pattern for space efficiency on desktops.

```css
/* Sidebar AppLayout Theme */
vaadin-app-layout::part(drawer) {
    background-color: var(--lumo-shade-90pct);
    color: var(--lumo-tint-90pct);
    border-right: none;
    box-shadow: var(--lumo-box-shadow-s);
    width: 280px;
}

vaadin-app-layout::part(navbar) {
    background: rgba(255, 255, 255, 0.8);
    backdrop-filter: blur(10px);
    border-bottom: 1px solid var(--lumo-contrast-10pct);
    box-shadow: 0 4px 12px rgba(0,0,0,0.03);
}
```

## Dashboard Grid Layout

Dashboards should fluidly adapt to screen sizes. NEVER manually calculate columns in Java; use CSS Grid.

- **Grid CSS**: `.dashboard-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: var(--lumo-space-m); }`
- **Spanning**: To make a widget span 2 columns on larger screens: `grid-column: span 2`.
- **Card Pattern**: Use a `Div` with a CSS class for shadow, border-radius, padding, and background color.
- **Responsiveness**: This approach provides auto-wrapping without the need for complex media queries.

## Card Component Pattern

Cards are the fundamental building blocks of modern UIs. They encapsulate content and actions.

- **Base CSS**: `background: var(--lumo-base-color); border-radius: var(--lumo-border-radius-l); box-shadow: var(--lumo-box-shadow-s); padding: var(--lumo-space-l);`
- **Hover Elevation**: `transition: box-shadow 0.3s ease, transform 0.3s ease;` and on hover: `box-shadow: var(--lumo-box-shadow-m); transform: translateY(-2px);`
- **Variants**: Create clickable variants with cursor pointer and stronger hover effects.
- **Structure**: A card often includes header, content, and footer sections (flexbox).

## Hero Section

For landing pages or main dashboards, a hero section adds visual impact.

- **Background**: Full-width gradient background (linear-gradient, radial-gradient, or mesh gradient approximations).
- **Layout**: Overlay content centered with Flexbox (`align-items: center; justify-content: center`).
- **Structure**: Pattern with title (`H1`), subtitle (`p`), and CTA button.

## Responsive Patterns

- **Mobile-first approach**: Design for the smallest screen (stacking elements), then enhance for larger screens (grids).
- **Lumo Utilities**: Utilize Lumo breakpoint utilities or `@media` queries.
- **Visibility**: Show/hide elements at breakpoints (e.g., hiding a secondary column on mobile).
- **Navigation**: Drawer behavior changes at different sizes (overlay on mobile, push on desktop).

## Master-Detail Pattern

- **Structure**: Use `SplitLayout` or a custom CSS Grid 2-column layout.
- **Layout**: List/Grid on left, detail panel on right.
- **Responsiveness**: Full-width stacking on mobile (hide detail until item clicked, or navigate to separate view).

## Scroll Containment

- **Conflicts**: Preventing scroll conflicts with `AppLayout`. Ensure main content areas scroll independently.
- **Overflow**: Apply `overflow: auto` or `overflow-y: auto` on content sections.
- **Sticky Elements**: Use sticky headers within scrollable areas (`position: sticky; top: 0`).

## Critical Rules

```
RULE: Avoid nesting more than 3 levels of VerticalLayout/HorizontalLayout. Use CSS Grid for complex structures.
RULE: For dashboard widgets, ALWAYS use CSS Grid with auto-fit/minmax. NEVER manually calculate columns.
RULE: ALWAYS use Lumo spacing variables for gaps, padding, margins. NEVER use pixel values.
RULE: Cards MUST have hover transitions. Static cards feel dead.
RULE: AppLayout sidebar MUST be styled — default unstyled sidebar is UNACCEPTABLE.
RULE: Mobile-first: design for smallest screen, then enhance for larger.
RULE: ALWAYS set a max-width on main content areas (e.g., 1400px) to prevent ultra-wide line lengths.
```

## See Examples

- `examples/DashboardLayout.java`
- `examples/dashboard-layout.css`
- `examples/SidebarLayout.java`
- `examples/sidebar-layout.css`

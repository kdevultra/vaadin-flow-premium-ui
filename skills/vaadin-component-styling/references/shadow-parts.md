# Vaadin Shadow DOM Parts Reference

This reference lists the available `::part()` selectors for common Vaadin components and provides practical styling examples. Use this when you need to deep-style Vaadin components via component-specific stylesheets (e.g., `vaadin-{component}.css`).

| Component | Available Parts | Example Use Case | CSS Example |
| :--- | :--- | :--- | :--- |
| **vaadin-button** | `label`, `prefix`, `suffix` | Styling the icon prefix color separately from text. | `::part(prefix) { color: var(--lumo-primary-color); }` |
| **vaadin-text-field** | `input-field`, `label`, `helper-text`, `error-message`, `clear-button` | Adding background color to input, bolding label. | `::part(input-field) { background-color: #f8fafc; }`<br>`::part(label) { font-weight: bold; }` |
| **vaadin-grid** | `cell`, `header-cell`, `body-cell`, `footer-cell`, `row`, `first-header-row-cell` | Styling header background and hover effects on rows. | `::part(header-cell) { background: #eee; }`<br>`::part(row):hover ::part(body-cell) { background: #f0f0f0; }` |
| **vaadin-dialog-overlay** / **vaadin-dialog** | `overlay`, `content`, `backdrop`, `header`, `footer`, `title` | Adding rounded corners to dialog and blur to backdrop. | `::part(overlay) { border-radius: 16px; }`<br>`::part(backdrop) { backdrop-filter: blur(4px); }` |
| **vaadin-app-layout** | `drawer`, `navbar`, `content` | Styling the sidebar background or navbar shadow. | `::part(drawer) { background-color: var(--lumo-shade-5pct); }` |
| **vaadin-tabs** | `tabs`, `back-button`, `forward-button` | Changing the gap between tabs. | `::part(tabs) { gap: 16px; }` |
| **vaadin-tab** | `content` | Changing padding or text styling inside a tab. | `::part(content) { padding: 12px 24px; font-weight: 500; }` |
| **vaadin-notification-card** | `content`, `overlay` | Rounded corners for toast notifications. | `::part(overlay) { border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.15); }` |
| **vaadin-select** | `toggle-button`, `input-field`, `label` | Styling the dropdown toggle arrow. | `::part(toggle-button) { color: var(--lumo-primary-color); }` |
| **vaadin-combo-box** | `input-field`, `toggle-button`, `clear-button`, `label` | Styling the input field and clear icon. | `::part(input-field) { border-radius: 6px; }` |
| **vaadin-date-picker** | `input-field`, `toggle-button`, `label` | Styling the calendar toggle icon. | `::part(toggle-button) { opacity: 0.8; }` |
| **vaadin-upload** | `primary-buttons`, `upload-button`, `drop-label` | Making the drop area look like a dashed zone. | `::part(drop-label) { border: 2px dashed #ccc; padding: 20px; }` |
| **vaadin-progress-bar** | `bar`, `value` | Creating a gradient progress bar. | `::part(value) { background: linear-gradient(90deg, blue, red); }` |
| **vaadin-checkbox** | `checkbox`, `label` | Styling the checkbox box itself. | `::part(checkbox) { border-radius: 4px; border-color: #888; }` |
| **vaadin-side-nav-item** | `content`, `toggle-button`, `link`, `children` | Styling navigation link hover states. | `::part(link):hover { background-color: rgba(0,0,0,0.05); }` |

## Notes
- These parts are fully supported in **Vaadin 24+**.
- Always apply these styles in the component-specific CSS files (e.g., `frontend/themes/{app}/components/vaadin-grid.css`) without using the `:host` selector unless you are targeting specific classes added to the component from Java.
- The `::part()` pseudo-element allows you to safely penetrate the Shadow DOM boundary without relying on deprecated selectors like `/deep/` or `::shadow`.

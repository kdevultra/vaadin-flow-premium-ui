---
name: vaadin-custom-components
description: >-
  Escape hatch for when stock Vaadin components can't achieve the desired effect.
  Covers creating custom Lit-based web components with Java API bridges, Lumo theme
  integration, property/event binding, and server-client communication patterns.
  Use only when native Vaadin components are insufficient.
---

# Vaadin Custom Components

This skill provides guidelines and patterns for creating custom Lit-based web components integrated with Vaadin Flow Java APIs. It serves as an escape hatch when standard Vaadin components are not sufficient.

## Decision Tree: Do You Need a Custom Component?

Before creating a new custom Lit component and Java bridge, go through this decision flowchart:

1. **Can it be done with CSS classes on a `Div`?**
   → **YES** → Don't make a custom component. Use existing DOM elements and style them.
2. **Can it be done with `::part()` on an existing component?**
   → **YES** → Don't make a custom component. Use Lumo theme extensions.
3. **Can it be done with `executeJs()` on a `Div`?**
   → **YES** → Consider a wrapper class, not a full custom component.
4. **Does it need complex client-side state, shadow DOM encapsulation, or a reusable API?**
   → **YES** → Create a custom Lit component.
5. **Does it need to be published as a Vaadin Add-on?**
   → **YES** → Definitely create a custom Lit component.

## Lit Component Basics

- **File location:** Place your Lit components in the `frontend/src/` directory of your Vaadin project.
- **Basic Lit component structure:**

```typescript
import { LitElement, html, css } from 'lit';
import { customElement, property } from 'lit/decorators.js';

@customElement('my-component')
export class MyComponent extends LitElement {
  static styles = css`
    :host {
      display: block;
      font-family: var(--lumo-font-family);
    }
    /* Use Lumo variables for design consistency */
  `;

  @property({ type: String }) label = '';
  @property({ type: Number }) value = 0;

  render() {
    return html`
      <div class="wrapper">
        <span>${this.label}</span>
        <span>${this.value}</span>
      </div>
    `;
  }
}
```

## Java Bridge Class

To use your custom web component in Vaadin Flow, you must create a corresponding Java API class.

- `@Tag("my-component")` — must match the custom element name exactly.
- `@JsModule("./src/my-component.ts")` — path relative to the `frontend/` directory.
- Extend `Component` (or another appropriate base class) to create general components.
- Implement property getters and setters using Vaadin's Element API:

```java
@Tag("my-component")
@JsModule("./src/my-component.ts")
public class MyComponent extends Component {
    
    public MyComponent() {}
    
    public void setLabel(String label) {
        getElement().setProperty("label", label);
    }
    
    public String getLabel() {
        return getElement().getProperty("label", "");
    }
    
    public void setValue(int value) {
        getElement().setProperty("value", value);
    }
    
    public int getValue() {
        return getElement().getProperty("value", 0);
    }
}
```

## Event Communication (Client → Server)

When client-side state changes and the server needs to be notified, dispatch a custom event from the Lit component.

- **Dispatching custom events from Lit:**

```typescript
this.dispatchEvent(new CustomEvent('value-changed', {
  detail: { value: this.value },
  bubbles: true,
  composed: true
}));
```

- **Listening in Java:**

```java
public Registration addValueChangeListener(ComponentEventListener<ValueChangeEvent> listener) {
    return addListener(ValueChangeEvent.class, listener);
}

@DomEvent("value-changed")
public static class ValueChangeEvent extends ComponentEvent<MyComponent> {
    private final int value;
    
    public ValueChangeEvent(MyComponent source, boolean fromClient,
            @EventData("event.detail.value") int value) {
        super(source, fromClient);
        this.value = value;
    }
    
    public int getValue() { return value; }
}
```

## Server → Client Communication

When the server needs to trigger an action or animation on the client side, use `callJsFunction()`.

- **Using `callJsFunction()` in Java:**

```java
public void animate() {
    getElement().callJsFunction("playAnimation");
}
```

- **Corresponding Lit method:**

```typescript
playAnimation() {
    this.shadowRoot!.querySelector('.content')?.animate(
        [{ opacity: 0 }, { opacity: 1 }],
        { duration: 300, easing: 'ease-out' }
    );
}
```

## @ClientCallable Pattern

The `@ClientCallable` pattern is useful for direct client-initiated server calls that don't neatly map to a DOM event, or when you need a simple RPC approach.

- **Handling on the server:**

```java
@ClientCallable
private void onAnimationComplete(String animationName) {
    // Handle on server
}
```

- **Calling from Lit:**

```typescript
// You can use the standard event approach:
this.dispatchEvent(new CustomEvent('animation-complete', {
    detail: { name: 'fadeIn' }
}));

// OR directly call the server method:
(this as any).$server.onAnimationComplete('fadeIn');
```

## Lumo Theme Integration in Lit Components

To ensure your custom components look like native Vaadin components, use Lumo CSS variables in your `static styles`.

- **Example implementation:**

```typescript
static styles = css`
    :host {
        font-family: var(--lumo-font-family);
        color: var(--lumo-body-text-color);
        border-radius: var(--lumo-border-radius-m);
        padding: var(--lumo-space-m);
        background: var(--lumo-base-color);
        box-shadow: var(--lumo-box-shadow-s);
    }
    .primary {
        color: var(--lumo-primary-text-color);
        background: var(--lumo-primary-color);
    }
    .muted {
        color: var(--lumo-secondary-text-color);
    }
`;
```

- **Why this works:** Lumo variables are defined on the document and naturally penetrate the shadow DOM via CSS custom property inheritance. This allows them to dynamically adapt to light/dark mode and other theme variants.

## Common Custom Component Recipes

1. **Animated Counter** — Counts up from 0 to target value with easing (full example provided in `examples/`).
2. **Circular Progress** — SVG circle leveraging `stroke-dashoffset` for animation to represent progress.
3. **Sparkline Chart** — A tiny inline SVG line chart suitable for embedding in data grids or cards.
4. **Gradient Text** — Text customized with CSS gradient fills using `background-clip: text`.
5. **Confetti Burst** — A Canvas-based particle animation for celebrations or achievements.
6. **Ripple Effect** — Material Design-style ripple feedback on user click interactions.
7. **Toast Notification** — Custom positioned, self-dismissing notification element, distinct from standard Vaadin Notifications.

## Dependency Management

- Vaadin automatically bundles frontend dependencies during the build process.
- If your Lit component requires external npm packages, add them to `package.json` in the project root.
- Vaadin's `frontend/` folder is actively monitored and served by the build tool (Vite in Vaadin 24+).

## Testing Custom Components

- **Browser DevTools:** Inspect the shadow DOM structure to verify styling and element placement.
- **Development Mode:** Use Vaadin's development mode hot-reload for rapid frontend changes.
- **Java Integration Tests:** Utilize `@SpringBootTest` alongside TestBench for full-stack integration and end-to-end testing.

## Critical Rules

```
RULE: Exhaust ALL native Vaadin + CSS options before creating a custom component.
RULE: Custom Lit components MUST use Lumo CSS variables. They MUST look like native Vaadin components.
RULE: ALWAYS create a Java API class for every custom component. Direct element manipulation from views is NOT acceptable.
RULE: Custom element names MUST contain a hyphen (web component spec requirement).
RULE: ALWAYS use @Tag and @JsModule annotations. NEVER use @HtmlImport (deprecated).
RULE: Events MUST be CustomEvent with bubbles: true and composed: true to cross shadow DOM.
RULE: ALWAYS handle the case where the component is detached — clean up observers, timers, etc.
```

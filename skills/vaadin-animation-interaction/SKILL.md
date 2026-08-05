---
name: vaadin-animation-interaction
description: >-
  Bring Vaadin Flow UIs to life with CSS animations, transitions, micro-interactions,
  loading states, and scroll-driven effects. Covers CSS keyframes, class-based triggers,
  skeleton loading, page transitions, and executeJs bridge for advanced effects.
  Use when adding motion, feedback, or interactive polish to Vaadin views.
---

# Vaadin Animation & Interaction Guide

This skill covers how to add high-quality, performant animations and micro-interactions to Vaadin Flow applications.

## Philosophy: Purposeful Motion

Motion in UI should not be purely decorative. It should serve functional purposes:
- **Confirm action:** Visual feedback when a button is pressed or an item is deleted.
- **Guide attention:** Draw the eye to important new elements (e.g., toast notifications).
- **Indicate state:** Show loading, processing, or success states clearly.
- **Provide context:** Use transitions to explain spatial relationships (e.g., modal expanding from a trigger).

**Performance-first approach:**
You must *only* animate `transform` and `opacity`. These properties are GPU-accelerated and do not trigger layout recalculations. Animate properties like `width`, `height`, or `margin` only in unavoidable circumstances, and be aware of the performance cost.

**Duration Guidelines:**
- Micro-interactions (hovers, clicks): **150ms - 300ms**
- State transitions (expanding panels): **300ms - 500ms**
- Page/View entrances: **400ms - 700ms**

**Easing Guidelines:**
- `ease`: Good default for general transitions.
- `ease-out`: For elements entering the screen (starts fast, slows down).
- `ease-in`: For elements leaving the screen (starts slow, speeds up).
- `cubic-bezier(0.4, 0, 0.2, 1)`: Standard Material Design easing for smooth, natural movement.

---

## CSS Transitions (The Foundation)

Every interactive element MUST have a transition. It makes the UI feel responsive and polished.

**Minimum Requirement:**
```css
/* Add this to your global interactive elements (buttons, cards, links, inputs) */
transition: all 0.2s ease;
```

**Standard Effects:**
- **Hover:** Scale slightly up, increase shadow elevation, shift color, or reveal underlines.
- **Focus:** Show a distinct ring or outline animation.
- **Active/Pressed:** Scale down slightly (e.g., `transform: scale(0.97)`) to mimic physical depression.

**Interactive Card Pattern:**
```css
.interactive-card {
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}
.interactive-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--lumo-box-shadow-l);
}
.interactive-card:active {
  transform: translateY(-1px);
  box-shadow: var(--lumo-box-shadow-s);
}
```

---

## CSS @keyframes Library

Use these common keyframes to build dynamic interfaces. Include the corresponding classes in your `animations.css` file.

1. **`fadeIn` / `fadeOut`** — Opacity 0→1 / 1→0
2. **`slideInUp` / `slideInDown` / `slideInLeft` / `slideInRight`** — Translate + Fade
3. **`scaleIn`** — scale(0.9) + opacity 0 → scale(1) + opacity 1
4. **`pulse`** — scale 1→1.05→1 (Draw attention)
5. **`shake`** — translateX left-right (Indicate error)
6. **`bounce`** — translateY with bounce easing
7. **`shimmer`** — Gradient sweep for loading placeholders
8. **`spin`** — 360deg rotation for loading spinners
9. **`ripple`** — Scale + fade out (Material button click)
10. **`slideReveal`** — Clip-path or height animation for content reveal
11. **`typewriter`** — Width animation with blinking cursor (Hero text)
12. **`float`** — Subtle Y oscillation (Decorative elements)

**Example Definition:**
```css
@keyframes slideInUp {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

.animate-slide-up {
  animation: slideInUp 0.4s ease-out forwards;
}
```

---

## Class-Based Animation Triggers from Java

Animations in Vaadin are typically triggered by adding CSS classes to components.

### 1. Entrance Animations (onAttach)
To animate an element as it enters the view, you must wait until it is actually attached to the DOM.

```java
@Override
protected void onAttach(AttachEvent event) {
    super.onAttach(event);
    // requestAnimationFrame ensures the element has its initial DOM state rendered
    // before applying the animation class, making the transition visible.
    getElement().executeJs(
        "requestAnimationFrame(() => this.classList.add('animate-fade-in'))"
    );
}
```

### 2. State Change Animations (e.g., Error Shake)
When triggering an animation for a temporary state, you should remove the class after the animation completes so it can be re-triggered later.

```java
public void showError() {
    // Add the class, then listen for the animationend event to remove it
    getElement().executeJs(
        "this.classList.add('animate-shake');" +
        "this.addEventListener('animationend', () => this.classList.remove('animate-shake'), {once: true});"
    );
}
```

---

## Skeleton Loading / Shimmer Screens

Never show a blank white screen while data is loading. Use Skeleton screens to indicate layout intent.

### CSS Setup
```css
@keyframes shimmer {
  0% { background-position: -200% 0; }
  100% { background-position: 200% 0; }
}

.skeleton {
  background: var(--lumo-contrast-10pct);
  border-radius: var(--lumo-border-radius-m);
}

.skeleton--shimmer {
  background: linear-gradient(
    90deg,
    var(--lumo-contrast-10pct) 25%,
    var(--lumo-contrast-20pct) 50%,
    var(--lumo-contrast-10pct) 75%
  );
  background-size: 200% 100%;
  animation: shimmer 1.5s ease-in-out infinite;
}

/* Shape Variants */
.skeleton--text { height: 1em; width: 100%; margin-bottom: 0.5em; }
.skeleton--title { height: 2em; width: 60%; margin-bottom: 1em; }
.skeleton--avatar { height: 40px; width: 40px; border-radius: 50%; }
.skeleton--image { height: 200px; width: 100%; }
```

### Java Pattern
1. Show skeleton components initially.
2. Fetch data asynchronously.
3. Replace skeletons with actual data components.

*(See `examples/SkeletonLoader.java` for a complete utility class).*

---

## Page Enter/Exit Transitions

Because Vaadin destroys and recreates DOM subtrees on navigation, you must wrap view content in a container to manage enter transitions reliably.

### 1. The Animated Container
```java
public class AnimatedView extends VerticalLayout {
    public AnimatedView() {
        addClassName("page-enter");
    }
    
    @Override
    protected void onAttach(AttachEvent event) {
        super.onAttach(event);
        getElement().executeJs(
            "requestAnimationFrame(() => this.classList.add('page-enter--active'))"
        );
    }
}
```

### 2. The CSS
```css
.page-enter {
  opacity: 0;
  transform: translateY(15px);
  transition: opacity 0.4s ease-out, transform 0.4s ease-out;
}

.page-enter.page-enter--active {
  opacity: 1;
  transform: translateY(0);
}
```
*Note: Exit animations are complex in Flow due to immediate component detachment on navigation. Focus primarily on entrance and in-page transitions.*

---

## Scroll-Triggered Effects (via executeJs)

For elements that should animate only when they scroll into view, use `IntersectionObserver`.

```java
protected void onAttach(AttachEvent event) {
    super.onAttach(event);
    getElement().executeJs(
        "const observer = new IntersectionObserver((entries) => {" +
        "  entries.forEach(e => {" +
        "    if (e.isIntersecting) {" +
        "      e.target.classList.add('revealed');" +
        "      observer.unobserve(e.target);" +
        "    }" +
        "  });" +
        "}, { threshold: 0.1 });" +
        "this.querySelectorAll('.reveal-on-scroll').forEach(el => observer.observe(el));"
    );
}
```

**CSS State:**
```css
.reveal-on-scroll {
  opacity: 0;
  transform: translateY(20px);
  transition: opacity 0.6s ease-out, transform 0.6s ease-out;
}
.reveal-on-scroll.revealed {
  opacity: 1;
  transform: translateY(0);
}
```

---

## executeJs Bridge — Advanced Patterns

**When to use executeJs vs CSS-only:**
- Use **CSS** for fixed animations (hovers, simple entrances, keyframes).
- Use **executeJs** when you need dynamic values (e.g., animating to a calculated height), scroll tracking, or coordinating animations with Java backend state.

**Callbacks on Animation Complete:**
```java
@ClientCallable
public void onAnimationComplete() {
    System.out.println("Animation finished on the client!");
}

// Triggering from JS:
getElement().executeJs(
    "this.addEventListener('animationend', () => this.$server.onAnimationComplete(), {once: true})"
);
```

**Passing Parameters Dynamically:**
```java
// Pass a dynamic value to CSS via custom properties
getElement().executeJs("this.style.setProperty('--progress', $0 + '%')", 75);
```

---

## Staggered List Animation

Animate lists so items appear sequentially.

**CSS:**
```css
.stagger-item {
  animation: slideInUp 0.4s ease backwards;
}
```

**Java Configuration:**
```java
for (int i = 0; i < items.size(); i++) {
    Div item = new Div();
    item.addClassName("stagger-item");
    // Set incremental delay
    item.getStyle().set("animation-delay", (i * 0.05) + "s");
    add(item);
}
```

---

## Critical Rules

```text
RULE: EVERY interactive element MUST have a CSS transition. Minimum: transition: all 0.2s ease.
RULE: ONLY animate transform and opacity. NEVER animate width, height, top, left, margin, padding.
RULE: ALWAYS use onAttach() for entry animations. NEVER use the constructor.
RULE: ALWAYS wrap animation class additions in requestAnimationFrame() for reliable triggering.
RULE: Prefer CSS animations over executeJs. CSS is GPU-accelerated and server-roundtrip-free.
RULE: Animation duration MUST be 150-700ms. Anything slower feels sluggish. Anything faster is invisible.
RULE: ALWAYS use ease or ease-out for entrances, ease-in for exits. NEVER use linear for UI animations.
RULE: Skeleton loading MUST be used for any async data load. Empty white space is UNACCEPTABLE.
```

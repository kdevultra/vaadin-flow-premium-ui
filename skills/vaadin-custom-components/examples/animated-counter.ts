import { LitElement, html, css } from 'lit';
import { customElement, property, state } from 'lit/decorators.js';

/**
 * AnimatedCounter is a Lit component that smoothly animates a number
 * counting up or down to a target value.
 *
 * Designed to integrate with Vaadin Flow and styled using Lumo properties.
 */
@customElement('animated-counter')
export class AnimatedCounter extends LitElement {
  
  static styles = css`
    :host {
      display: inline-flex;
      align-items: baseline;
      font-family: var(--lumo-font-family);
      color: var(--lumo-primary-text-color);
      font-size: var(--lumo-font-size-l);
      font-weight: 600;
      white-space: nowrap;
    }

    .prefix, .suffix {
      color: var(--lumo-secondary-text-color);
      font-size: var(--lumo-font-size-m);
      font-weight: 500;
    }

    .prefix {
      margin-right: var(--lumo-space-xs);
    }

    .suffix {
      margin-left: var(--lumo-space-xs);
    }
  `;

  // Target value to count towards
  @property({ type: Number }) target = 0;
  
  // Animation duration in milliseconds
  @property({ type: Number }) duration = 2000;
  
  // Optional prefix string (e.g., '$')
  @property({ type: String }) prefix = '';
  
  // Optional suffix string (e.g., '%')
  @property({ type: String }) suffix = '';

  // Internal state holding the currently displayed value
  @state() private currentValue = 0;

  private animationFrameId?: number;
  private startTime?: number;
  private startValue = 0;

  connectedCallback() {
    super.connectedCallback();
    this.playAnimation();
  }

  updated(changedProperties: Map<string, any>) {
    if (changedProperties.has('target')) {
      this.playAnimation();
    }
  }

  disconnectedCallback() {
    super.disconnectedCallback();
    // Prevent memory leaks / background work when component is detached
    if (this.animationFrameId) {
      cancelAnimationFrame(this.animationFrameId);
    }
  }

  /**
   * Triggers the animation from the current value to the target value.
   * Exposed as a public method callable from the Java bridge.
   */
  public playAnimation() {
    if (this.animationFrameId) {
      cancelAnimationFrame(this.animationFrameId);
    }
    
    this.startValue = this.currentValue;
    this.startTime = performance.now();
    
    const animate = (currentTime: number) => {
      const elapsedTime = currentTime - (this.startTime || currentTime);
      const progress = Math.min(elapsedTime / this.duration, 1);
      
      // ease-out cubic for a smooth deceleration effect
      const easeProgress = 1 - Math.pow(1 - progress, 3);
      
      this.currentValue = Math.round(this.startValue + (this.target - this.startValue) * easeProgress);
      
      if (progress < 1) {
        this.animationFrameId = requestAnimationFrame(animate);
      } else {
        this.currentValue = this.target;
        // Notify the server/parent that the animation has completed
        this.dispatchEvent(new CustomEvent('animation-complete', {
          detail: { target: this.target },
          bubbles: true,
          composed: true
        }));
      }
    };
    
    this.animationFrameId = requestAnimationFrame(animate);
  }

  render() {
    // Format the number securely for the user's locale with proper separators
    const formattedNumber = new Intl.NumberFormat(navigator.language).format(this.currentValue);
    
    return html`
      ${this.prefix ? html`<span class="prefix">${this.prefix}</span>` : ''}
      <span class="value">${formattedNumber}</span>
      ${this.suffix ? html`<span class="suffix">${this.suffix}</span>` : ''}
    `;
  }
}

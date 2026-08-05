package com.example.components;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.shared.Registration;

/**
 * A custom Lit-based web component wrapper that animates a counter 
 * from its current value to a specified target value.
 */
@Tag("animated-counter")
@JsModule("./src/animated-counter.ts")
public class AnimatedCounter extends Component implements HasSize {

    /**
     * Default constructor creating an empty, zero-initialized counter.
     */
    public AnimatedCounter() {
    }

    /**
     * Factory method for creating an AnimatedCounter quickly.
     *
     * @param target The target value to count to.
     * @param prefix The prefix string to display before the number.
     * @return A newly configured AnimatedCounter instance.
     */
    public static AnimatedCounter create(int target, String prefix) {
        AnimatedCounter counter = new AnimatedCounter();
        counter.setTarget(target);
        counter.setPrefix(prefix);
        return counter;
    }

    /**
     * Sets the target value for the counter.
     * Setting this value automatically triggers the animation on the client side.
     *
     * @param target The number to count towards.
     */
    public void setTarget(int target) {
        getElement().setProperty("target", target);
    }

    /**
     * @return The current target value of the counter.
     */
    public int getTarget() {
        return getElement().getProperty("target", 0);
    }

    /**
     * Sets the duration of the animation.
     *
     * @param duration Animation duration in milliseconds.
     */
    public void setDuration(int duration) {
        getElement().setProperty("duration", duration);
    }

    /**
     * @return The duration of the animation in milliseconds.
     */
    public int getDuration() {
        return getElement().getProperty("duration", 2000);
    }

    /**
     * Sets the prefix displayed before the number.
     *
     * @param prefix A string prefix (e.g., "$")
     */
    public void setPrefix(String prefix) {
        getElement().setProperty("prefix", prefix);
    }

    /**
     * @return The currently configured prefix.
     */
    public String getPrefix() {
        return getElement().getProperty("prefix", "");
    }

    /**
     * Sets the suffix displayed after the number.
     *
     * @param suffix A string suffix (e.g., "%")
     */
    public void setSuffix(String suffix) {
        getElement().setProperty("suffix", suffix);
    }

    /**
     * @return The currently configured suffix.
     */
    public String getSuffix() {
        return getElement().getProperty("suffix", "");
    }

    /**
     * Manually triggers the counting animation via client-side function call.
     */
    public void playAnimation() {
        getElement().callJsFunction("playAnimation");
    }

    /**
     * Event fired when the counter reaches its target value.
     */
    @DomEvent("animation-complete")
    public static class AnimationCompleteEvent extends ComponentEvent<AnimatedCounter> {
        private final int target;

        public AnimationCompleteEvent(AnimatedCounter source, boolean fromClient,
                                      @EventData("event.detail.target") int target) {
            super(source, fromClient);
            this.target = target;
        }

        /**
         * @return The target value that the counter successfully reached.
         */
        public int getTarget() {
            return target;
        }
    }

    /**
     * Adds a listener for the animation completion event.
     *
     * @param listener The listener to notify.
     * @return A Registration that can be used to unregister the listener.
     */
    public Registration addAnimationCompleteListener(ComponentEventListener<AnimationCompleteEvent> listener) {
        return addListener(AnimationCompleteEvent.class, listener);
    }
}

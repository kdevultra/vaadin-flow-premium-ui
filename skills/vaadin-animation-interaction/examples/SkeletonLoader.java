package com.example.animations;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

/**
 * Utility class for generating Skeleton loading screens and elements.
 * Prevents "empty white screen" syndrome while waiting for data.
 */
public class SkeletonLoader {

    /**
     * Creates a standard shimmer text block.
     * @return Div acting as a text skeleton
     */
    public static Div text() {
        Div skeleton = new Div();
        skeleton.addClassNames("skeleton", "skeleton--shimmer", "skeleton--text");
        return skeleton;
    }

    /**
     * Creates a standard shimmer title block.
     * @return Div acting as a title skeleton
     */
    public static Div title() {
        Div skeleton = new Div();
        skeleton.addClassNames("skeleton", "skeleton--shimmer", "skeleton--title");
        return skeleton;
    }

    /**
     * Creates a circular shimmer avatar.
     * @return Div acting as an avatar skeleton
     */
    public static Div avatar() {
        Div skeleton = new Div();
        skeleton.addClassNames("skeleton", "skeleton--shimmer", "skeleton--avatar");
        return skeleton;
    }

    /**
     * Creates a rectangular image/media block.
     * @return Div acting as an image skeleton
     */
    public static Div image() {
        Div skeleton = new Div();
        skeleton.addClassNames("skeleton", "skeleton--shimmer", "skeleton--image");
        return skeleton;
    }

    /**
     * Creates a standard card shape skeleton.
     * @return Div acting as a card skeleton
     */
    public static Div card() {
        Div skeleton = new Div();
        skeleton.addClassNames("skeleton", "skeleton--shimmer", "skeleton--card");
        return skeleton;
    }

    /**
     * Helper method to generate an array of skeletons with staggered animation delays.
     */
    public static Div[] textLines(int count) {
        Div[] lines = new Div[count];
        for (int i = 0; i < count; i++) {
            lines[i] = text();
        }
        return lines;
    }

    /**
     * Example: Creates a full dashboard loading skeleton state.
     * Replaces an empty screen with a fully laid-out structure that pulses/shimmers.
     */
    public static VerticalLayout createDashboardSkeleton() {
        VerticalLayout layout = new VerticalLayout();
        layout.setWidthFull();
        layout.setPadding(true);

        // Header Skeleton
        layout.add(title());
        
        // Stats Row Skeleton
        HorizontalLayout statsRow = new HorizontalLayout();
        statsRow.setWidthFull();
        for(int i = 0; i < 4; i++) {
            Div statCard = card();
            statCard.getStyle().set("flex", "1");
            statsRow.add(statCard);
        }
        layout.add(statsRow);

        // Main Content Area Skeleton
        HorizontalLayout mainRow = new HorizontalLayout();
        mainRow.setWidthFull();
        
        // Left Column (List)
        VerticalLayout leftCol = new VerticalLayout();
        leftCol.getStyle().set("flex", "2");
        leftCol.add(title());
        for (int i = 0; i < 5; i++) {
            HorizontalLayout listItem = new HorizontalLayout(avatar(), text());
            listItem.setWidthFull();
            listItem.setAlignItems(com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment.CENTER);
            leftCol.add(listItem);
        }
        
        // Right Column (Chart/Image)
        VerticalLayout rightCol = new VerticalLayout();
        rightCol.getStyle().set("flex", "1");
        rightCol.add(image());
        
        mainRow.add(leftCol, rightCol);
        layout.add(mainRow);
        
        return layout;
    }
}

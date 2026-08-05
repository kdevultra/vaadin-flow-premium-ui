package com.example.application.views.profile;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * User Profile Pattern.
 * A rich user profile view highlighting user identity, statistics, and recent activity.
 */
@Route("profile")
@PageTitle("Profile")
@CssImport("./styles/examples/user-profile.css")
public class UserProfileView extends Div {

    public UserProfileView() {
        addClassName("profile-view");
        
        Div container = new Div();
        container.addClassName("profile-container");

        container.add(
            createCoverAndAvatar(),
            createInfoSection(),
            createStatsSection(),
            createActivitySection()
        );

        add(container);
    }

    private Div createCoverAndAvatar() {
        Div headerArea = new Div();
        headerArea.addClassName("profile-header-area");

        Div cover = new Div();
        cover.addClassName("profile-cover");

        Div avatarContainer = new Div();
        avatarContainer.addClassName("profile-avatar-container");
        
        Div avatar = new Div();
        avatar.addClassName("profile-avatar");
        // In a real app, set background image here
        avatar.setText("JD");

        avatarContainer.add(avatar);
        headerArea.add(cover, avatarContainer);
        return headerArea;
    }

    private Div createInfoSection() {
        Div infoSection = new Div();
        infoSection.addClassName("profile-info");

        H2 name = new H2("Jane Doe");
        name.addClassName("profile-name");

        Span role = new Span("Senior UX Designer at TechCorp");
        role.addClassName("profile-role");

        Paragraph bio = new Paragraph("Passionate about creating intuitive and beautiful user interfaces. Coffee enthusiast, weekend hiker, and open-source contributor.");
        bio.addClassName("profile-bio");

        Button editBtn = new Button("Edit Profile", new Icon(VaadinIcon.EDIT));
        editBtn.addThemeVariants(ButtonVariant.LUMO_SMALL);
        editBtn.addClassName("profile-edit-btn");

        infoSection.add(name, role, bio, editBtn);
        return infoSection;
    }

    private HorizontalLayout createStatsSection() {
        HorizontalLayout stats = new HorizontalLayout();
        stats.addClassName("profile-stats");
        stats.setWidthFull();
        stats.setJustifyContentMode(VerticalLayout.JustifyContentMode.CENTER);

        stats.add(
            createStat("245", "Posts"),
            createStat("12.5k", "Followers"),
            createStat("1,024", "Following")
        );

        return stats;
    }

    private Div createStat(String value, String label) {
        Div stat = new Div();
        stat.addClassName("profile-stat");

        Span valueSpan = new Span(value);
        valueSpan.addClassName("profile-stat__value");

        Span labelSpan = new Span(label);
        labelSpan.addClassName("profile-stat__label");

        stat.add(valueSpan, labelSpan);
        return stat;
    }

    private Div createActivitySection() {
        Div section = new Div();
        section.addClassName("profile-activity-section");

        H2 title = new H2("Recent Activity");
        title.addClassName("section-title");
        
        Div feed = new Div();
        feed.addClassName("activity-feed");

        feed.add(
            createActivityItem(VaadinIcon.HEART, "Liked a post by <strong>John Smith</strong>", "2 hours ago", "activity-item--like"),
            createActivityItem(VaadinIcon.COMMENT, "Commented on <strong>Project Alpha Launch</strong>", "5 hours ago", "activity-item--comment"),
            createActivityItem(VaadinIcon.UPLOAD, "Published a new design resource", "Yesterday", "activity-item--upload"),
            createActivityItem(VaadinIcon.STAR, "Starred repository <strong>vaadin/flow</strong>", "2 days ago", "activity-item--star")
        );

        section.add(title, feed);
        return section;
    }

    private HorizontalLayout createActivityItem(VaadinIcon icon, String htmlContent, String time, String modifierClass) {
        HorizontalLayout item = new HorizontalLayout();
        item.addClassNames("activity-item", modifierClass);
        item.setAlignItems(VerticalLayout.Alignment.CENTER);
        item.setWidthFull();

        Div iconContainer = new Div();
        iconContainer.addClassName("activity-item__icon-container");
        Icon itemIcon = icon.create();
        itemIcon.addClassName("activity-item__icon");
        iconContainer.add(itemIcon);

        Div contentContainer = new Div();
        contentContainer.addClassName("activity-item__content");
        
        Span content = new Span();
        content.getElement().setProperty("innerHTML", htmlContent);
        content.addClassName("activity-item__text");

        Span timeSpan = new Span(time);
        timeSpan.addClassName("activity-item__time");

        contentContainer.add(content, timeSpan);
        
        item.add(iconContainer, contentContainer);
        item.expand(contentContainer);
        
        return item;
    }
}

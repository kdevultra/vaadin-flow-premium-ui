package com.example.application.views.settings;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Modern Settings Pattern.
 * A structured, tabbed settings interface for managing user preferences.
 */
@Route("settings")
@PageTitle("Settings")
@CssImport("./styles/examples/modern-settings.css")
public class ModernSettingsView extends Div {

    private Div contentContainer;
    private Div profilePanel;
    private Div notificationsPanel;
    private Div securityPanel;

    public ModernSettingsView() {
        addClassName("settings-page");

        H2 title = new H2("Settings");
        title.addClassName("settings-title");
        add(title);

        Tabs tabs = new Tabs();
        Tab profileTab = new Tab("Profile");
        Tab notificationsTab = new Tab("Notifications");
        Tab securityTab = new Tab("Security");
        tabs.add(profileTab, notificationsTab, securityTab);
        tabs.addClassName("settings-tabs");
        add(tabs);

        contentContainer = new Div();
        contentContainer.addClassName("settings-content");

        profilePanel = createProfilePanel();
        notificationsPanel = createNotificationsPanel();
        securityPanel = createSecurityPanel();

        notificationsPanel.setVisible(false);
        securityPanel.setVisible(false);

        contentContainer.add(profilePanel, notificationsPanel, securityPanel);
        add(contentContainer);

        tabs.addSelectedChangeListener(event -> {
            profilePanel.setVisible(false);
            notificationsPanel.setVisible(false);
            securityPanel.setVisible(false);

            if (event.getSelectedTab().equals(profileTab)) {
                profilePanel.setVisible(true);
            } else if (event.getSelectedTab().equals(notificationsTab)) {
                notificationsPanel.setVisible(true);
            } else if (event.getSelectedTab().equals(securityTab)) {
                securityPanel.setVisible(true);
            }
        });
    }

    private Div createProfilePanel() {
        Div panel = new Div();
        
        Div section = new Div();
        section.addClassName("settings-section");
        
        H3 sectionTitle = new H3("Public Profile");
        sectionTitle.addClassName("settings-section-title");

        // Avatar
        Div avatarArea = new Div();
        avatarArea.addClassName("avatar-upload");
        Icon uploadIcon = VaadinIcon.CAMERA.create();
        Span uploadText = new Span("Upload Photo");
        avatarArea.add(uploadIcon, uploadText);

        TextField nameField = new TextField("Display Name");
        nameField.setWidthFull();
        nameField.setValue("Jane Doe");

        EmailField emailField = new EmailField("Email Address");
        emailField.setWidthFull();
        emailField.setValue("jane.doe@example.com");

        TextArea bioArea = new TextArea("Bio");
        bioArea.setWidthFull();
        bioArea.setHeight("100px");
        bioArea.setValue("Software Engineer and UI enthusiast.");

        Button saveBtn = new Button("Save Changes");
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        saveBtn.addClassName("settings-save-btn");
        saveBtn.addClickListener(e -> showSuccess("Profile updated successfully."));

        VerticalLayout form = new VerticalLayout(avatarArea, nameField, emailField, bioArea, saveBtn);
        form.setPadding(false);
        form.setAlignItems(VerticalLayout.Alignment.START);

        section.add(sectionTitle, form);
        panel.add(section);
        return panel;
    }

    private Div createNotificationsPanel() {
        Div panel = new Div();
        
        Div section = new Div();
        section.addClassName("settings-section");
        H3 sectionTitle = new H3("Email Notifications");
        sectionTitle.addClassName("settings-section-title");

        section.add(sectionTitle);
        section.add(createToggleRow("Marketing Emails", "Receive emails about new products, features, and more."));
        section.add(createToggleRow("Security Alerts", "Get notified about important security updates and logins."));
        section.add(createToggleRow("Activity Summary", "Weekly summary of your account activity."));

        Button saveBtn = new Button("Save Preferences");
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        saveBtn.addClassName("settings-save-btn");
        saveBtn.addClickListener(e -> showSuccess("Notification preferences saved."));
        section.add(saveBtn);

        panel.add(section);
        return panel;
    }

    private Div createSecurityPanel() {
        Div panel = new Div();
        
        Div section = new Div();
        section.addClassName("settings-section");
        H3 sectionTitle = new H3("Change Password");
        sectionTitle.addClassName("settings-section-title");

        PasswordField currentPwd = new PasswordField("Current Password");
        currentPwd.setWidthFull();
        
        PasswordField newPwd = new PasswordField("New Password");
        newPwd.setWidthFull();

        PasswordField confirmPwd = new PasswordField("Confirm New Password");
        confirmPwd.setWidthFull();

        Button updatePwdBtn = new Button("Update Password");
        updatePwdBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        updatePwdBtn.addClassName("settings-save-btn");
        updatePwdBtn.addClickListener(e -> showSuccess("Password updated securely."));

        VerticalLayout pwdForm = new VerticalLayout(currentPwd, newPwd, confirmPwd, updatePwdBtn);
        pwdForm.setPadding(false);
        pwdForm.setAlignItems(VerticalLayout.Alignment.START);

        section.add(sectionTitle, pwdForm);

        Div twoFactorSection = new Div();
        twoFactorSection.addClassName("settings-section");
        twoFactorSection.getStyle().set("margin-top", "var(--lumo-space-l)");
        H3 twoFactorTitle = new H3("Two-Factor Authentication");
        twoFactorTitle.addClassName("settings-section-title");
        twoFactorSection.add(twoFactorTitle, createToggleRow("Enable 2FA", "Add an extra layer of security to your account."));

        panel.add(section, twoFactorSection);
        return panel;
    }

    private HorizontalLayout createToggleRow(String labelText, String descText) {
        HorizontalLayout row = new HorizontalLayout();
        row.addClassName("settings-row");
        row.setWidthFull();
        row.setAlignItems(VerticalLayout.Alignment.CENTER);
        row.setJustifyContentMode(VerticalLayout.JustifyContentMode.BETWEEN);

        Div textContainer = new Div();
        Span label = new Span(labelText);
        label.addClassName("settings-row__label");
        Paragraph desc = new Paragraph(descText);
        desc.addClassName("settings-row__description");
        textContainer.add(label, desc);

        // Native checkbox styled as toggle (requires custom CSS)
        com.vaadin.flow.component.checkbox.Checkbox toggle = new com.vaadin.flow.component.checkbox.Checkbox();
        toggle.addClassName("settings-toggle");

        row.add(textContainer, toggle);
        row.expand(textContainer);
        return row;
    }

    private void showSuccess(String message) {
        Notification notification = Notification.show(message, 3000, Notification.Position.BOTTOM_CENTER);
        notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }
}

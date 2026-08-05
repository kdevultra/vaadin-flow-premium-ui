package com.example.application.views.login;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Glass Login Pattern.
 * A visually striking login screen utilizing a glassmorphism aesthetic
 * over an animated gradient background.
 */
@Route("login")
@PageTitle("Login")
@CssImport("./styles/examples/glass-login.css")
public class GlassLoginView extends Div {

    public GlassLoginView() {
        addClassName("login-background");
        setSizeFull();

        Div glassCard = new Div();
        glassCard.addClassName("glass-card");

        // Logo
        Div logo = new Div();
        logo.addClassName("login-logo");
        logo.add(new Span("AppLogo"));

        // Title
        H1 title = new H1("Welcome back");
        title.addClassName("login-title");
        Paragraph subtitle = new Paragraph("Please enter your details to sign in.");
        subtitle.addClassName("login-subtitle");

        // Form fields
        Div form = new Div();
        form.addClassName("login-form");

        EmailField email = new EmailField("Email");
        email.setWidthFull();
        
        PasswordField password = new PasswordField("Password");
        password.setWidthFull();

        Checkbox rememberMe = new Checkbox("Remember me");
        Anchor forgotPassword = new Anchor("#", "Forgot password?");
        forgotPassword.addClassName("login-link");

        HorizontalLayout formOptions = new HorizontalLayout(rememberMe, forgotPassword);
        formOptions.setWidthFull();
        formOptions.setJustifyContentMode(VerticalLayout.JustifyContentMode.BETWEEN);
        formOptions.setAlignItems(VerticalLayout.Alignment.CENTER);
        formOptions.addClassName("login-options");

        Button loginButton = new Button("Sign in");
        loginButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        loginButton.addClassName("login-button");
        loginButton.setWidthFull();

        form.add(email, password, formOptions, loginButton);

        // Footer links
        Div footer = new Div();
        footer.addClassName("login-footer");
        Span noAccount = new Span("Don't have an account? ");
        Anchor signUp = new Anchor("#", "Sign up");
        signUp.addClassName("login-link");
        footer.add(noAccount, signUp);

        glassCard.add(logo, title, subtitle, form, footer);
        add(glassCard);
    }
}

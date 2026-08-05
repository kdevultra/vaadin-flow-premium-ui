package com.example.application.views.chat;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Chat Interface Pattern.
 * A real-time messaging interface with sent/received message bubbles.
 */
@Route("chat")
@PageTitle("Chat")
@CssImport("./styles/examples/chat-interface.css")
public class ChatInterface extends Div {

    private Div messagesArea;
    private TextField inputField;

    public ChatInterface() {
        addClassName("chat-container");
        setSizeFull();

        add(createHeader(), createMessagesArea(), createInputBar());
    }

    private HorizontalLayout createHeader() {
        HorizontalLayout header = new HorizontalLayout();
        header.addClassName("chat-header");
        header.setWidthFull();
        header.setAlignItems(HorizontalLayout.Alignment.CENTER);

        Div avatar = new Div();
        avatar.addClassName("chat-header__avatar");
        avatar.setText("JD");

        Div info = new Div();
        info.addClassName("chat-header__info");
        
        Span name = new Span("Jane Doe");
        name.addClassName("chat-header__name");
        
        HorizontalLayout statusLayout = new HorizontalLayout();
        statusLayout.setAlignItems(HorizontalLayout.Alignment.CENTER);
        statusLayout.setSpacing(false);
        
        Div statusDot = new Div();
        statusDot.addClassName("chat-header__status-dot");
        Span statusText = new Span("Online");
        statusText.addClassName("chat-header__status-text");
        
        statusLayout.add(statusDot, statusText);
        info.add(name, statusLayout);

        Button moreBtn = new Button(new Icon(VaadinIcon.ELLIPSIS_DOTS_V));
        moreBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        header.add(avatar, info, moreBtn);
        header.expand(info);
        
        return header;
    }

    private Div createMessagesArea() {
        messagesArea = new Div();
        messagesArea.addClassName("chat-messages");
        messagesArea.setWidthFull();

        // Sample messages
        messagesArea.add(createMessage("Hey, how is the project going?", "10:30 AM", false));
        messagesArea.add(createMessage("It's going well! I just finished the dashboard pattern.", "10:32 AM", true));
        messagesArea.add(createMessage("That's great. Can you push the code?", "10:33 AM", false));
        
        // Typing indicator
        messagesArea.add(createTypingIndicator());

        return messagesArea;
    }

    private Div createMessage(String text, String time, boolean isSent) {
        Div messageWrapper = new Div();
        messageWrapper.addClassNames("message-wrapper", isSent ? "message-wrapper--sent" : "message-wrapper--received");

        Div message = new Div();
        message.addClassNames("message", isSent ? "message--sent" : "message--received");

        Span textSpan = new Span(text);
        textSpan.addClassName("message__text");

        Span timeSpan = new Span(time);
        timeSpan.addClassName("message__time");

        message.add(textSpan, timeSpan);
        messageWrapper.add(message);
        
        return messageWrapper;
    }

    private Div createTypingIndicator() {
        Div wrapper = new Div();
        wrapper.addClassNames("message-wrapper", "message-wrapper--received");
        wrapper.setId("typing-indicator-wrapper");
        
        Div message = new Div();
        message.addClassNames("message", "message--received", "typing-indicator");
        
        message.add(new Span(), new Span(), new Span());
        wrapper.add(message);
        
        return wrapper;
    }

    private HorizontalLayout createInputBar() {
        HorizontalLayout inputBar = new HorizontalLayout();
        inputBar.addClassName("chat-input-bar");
        inputBar.setWidthFull();
        inputBar.setAlignItems(HorizontalLayout.Alignment.CENTER);

        inputField = new TextField();
        inputField.setPlaceholder("Type a message...");
        inputField.setWidthFull();
        inputField.addClassName("chat-input__field");

        Button sendBtn = new Button(new Icon(VaadinIcon.PAPERPLANE));
        sendBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        sendBtn.addClassName("chat-input__send-btn");
        
        sendBtn.addClickListener(e -> sendMessage());
        inputField.addKeyPressListener(Key.ENTER, e -> sendMessage());

        inputBar.add(inputField, sendBtn);
        inputBar.expand(inputField);
        
        return inputBar;
    }

    private void sendMessage() {
        String text = inputField.getValue();
        if (!text.trim().isEmpty()) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a"));
            
            // Remove typing indicator temporarily
            messagesArea.getChildren()
                .filter(c -> "typing-indicator-wrapper".equals(c.getId().orElse("")))
                .findFirst()
                .ifPresent(messagesArea::remove);
                
            messagesArea.add(createMessage(text, time, true));
            inputField.clear();
            
            // Re-add typing indicator at bottom to simulate reply
            messagesArea.add(createTypingIndicator());
            
            // Scroll to bottom (requires JS in real app)
            messagesArea.getElement().executeJs("this.scrollTop = this.scrollHeight;");
        }
    }
}

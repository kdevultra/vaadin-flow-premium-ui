package com.example.application.views.dashboard;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Admin Dashboard Pattern.
 * Features a top toolbar, 4 responsive stat cards, a main chart area placeholder,
 * and a recent activity data grid.
 * Uses examples/admin-dashboard.css for styling.
 */
@Route("dashboard")
@PageTitle("Dashboard")
@CssImport("./styles/examples/admin-dashboard.css")
public class AdminDashboard extends VerticalLayout {

    public AdminDashboard() {
        addClassName("dashboard-view");
        setSpacing(false);
        setPadding(false);
        setSizeFull();

        add(createToolbar(), createStatCards(), createChartArea(), createGridSection());
    }

    private HorizontalLayout createToolbar() {
        HorizontalLayout toolbar = new HorizontalLayout();
        toolbar.addClassName("dashboard-toolbar");
        toolbar.setWidthFull();
        toolbar.setAlignItems(Alignment.CENTER);

        H2 title = new H2("Dashboard Overview");
        title.addClassName("dashboard-title");

        Span dateRange = new Span(LocalDate.now().minusDays(30).format(DateTimeFormatter.ofPattern("MMM dd")) + " - " + LocalDate.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        dateRange.addClassName("dashboard-date-range");

        Button exportBtn = new Button("Export", new Icon(VaadinIcon.DOWNLOAD));
        exportBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        Button reportBtn = new Button("Generate Report", new Icon(VaadinIcon.PLUS));
        reportBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        HorizontalLayout actions = new HorizontalLayout(dateRange, exportBtn, reportBtn);
        actions.setAlignItems(Alignment.CENTER);
        
        toolbar.add(title, actions);
        toolbar.expand(title);
        return toolbar;
    }

    private Div createStatCards() {
        Div grid = new Div();
        grid.addClassName("stat-cards-grid");

        grid.add(
            createStatCard("Revenue", "$124,500", "+14.5%", true, VaadinIcon.DOLLAR, "revenue"),
            createStatCard("Users", "45,231", "+5.2%", true, VaadinIcon.USERS, "users"),
            createStatCard("Orders", "1,205", "-2.1%", false, VaadinIcon.CART, "orders"),
            createStatCard("Conversion", "3.8%", "+1.1%", true, VaadinIcon.CHART_LINE, "conversion")
        );

        return grid;
    }

    private Div createStatCard(String title, String value, String trend, boolean positive, VaadinIcon icon, String themeSuffix) {
        Div card = new Div();
        card.addClassNames("stat-card", "stat-card--" + themeSuffix);

        Icon cardIcon = icon.create();
        cardIcon.addClassName("stat-card__icon");

        Span titleSpan = new Span(title);
        titleSpan.addClassName("stat-card__label");

        Span valueSpan = new Span(value);
        valueSpan.addClassName("stat-card__value");

        Span trendSpan = new Span(trend);
        trendSpan.addClassNames("stat-card__trend", positive ? "stat-card__trend--positive" : "stat-card__trend--negative");
        
        Icon trendIcon = (positive ? VaadinIcon.ARROW_UP : VaadinIcon.ARROW_DOWN).create();
        trendSpan.addComponentAsFirst(trendIcon);

        Div header = new Div(titleSpan, cardIcon);
        header.addClassName("stat-card__header");

        Div content = new Div(valueSpan, trendSpan);
        content.addClassName("stat-card__content");

        card.add(header, content);
        return card;
    }

    private Div createChartArea() {
        Div chartArea = new Div();
        chartArea.addClassName("chart-area");
        
        Span placeholderText = new Span("Chart Area Placeholder");
        placeholderText.addClassName("chart-area__text");
        chartArea.add(placeholderText);
        
        return chartArea;
    }

    private Div createGridSection() {
        Div section = new Div();
        section.addClassName("dashboard-grid-section");

        H2 sectionTitle = new H2("Recent Transactions");
        sectionTitle.addClassName("dashboard-grid-title");

        Grid<Transaction> grid = new Grid<>(Transaction.class, false);
        grid.addClassName("dashboard-grid");
        
        grid.addColumn(Transaction::getId).setHeader("ID").setAutoWidth(true);
        grid.addColumn(Transaction::getCustomer).setHeader("Customer").setFlexGrow(1);
        grid.addColumn(Transaction::getAmount).setHeader("Amount").setAutoWidth(true);
        grid.addComponentColumn(tx -> {
            Span badge = new Span(tx.getStatus());
            badge.addClassNames("badge", "badge--" + tx.getStatus().toLowerCase());
            return badge;
        }).setHeader("Status").setAutoWidth(true);
        grid.addColumn(Transaction::getDate).setHeader("Date").setAutoWidth(true);

        grid.setItems(
            new Transaction("TX-1001", "Acme Corp", "$1,200.00", "Completed", "2023-10-25"),
            new Transaction("TX-1002", "Globex Inc", "$450.50", "Pending", "2023-10-26"),
            new Transaction("TX-1003", "Soylent Corp", "$3,400.00", "Completed", "2023-10-26"),
            new Transaction("TX-1004", "Initech", "$89.99", "Failed", "2023-10-27")
        );
        
        grid.setAllRowsVisible(true);

        section.add(sectionTitle, grid);
        return section;
    }

    // Dummy data class
    public static class Transaction {
        private String id;
        private String customer;
        private String amount;
        private String status;
        private String date;

        public Transaction(String id, String customer, String amount, String status, String date) {
            this.id = id;
            this.customer = customer;
            this.amount = amount;
            this.status = status;
            this.date = date;
        }
        public String getId() { return id; }
        public String getCustomer() { return customer; }
        public String getAmount() { return amount; }
        public String getStatus() { return status; }
        public String getDate() { return date; }
    }
}

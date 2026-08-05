package com.example.application.views;

import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "dashboard", layout = SidebarLayout.class)
@PageTitle("Dashboard")
@CssImport("./styles/dashboard-layout.css")
public class DashboardLayout extends VerticalLayout {

    public DashboardLayout() {
        addClassName("dashboard-view");
        setSizeFull();
        setPadding(true);
        setSpacing(false);

        // Header
        H2 header = new H2("Overview");
        header.addClassName("dashboard-header");
        add(header);

        // Grid Container
        Div grid = new Div();
        grid.addClassName("dashboard-grid");

        // Stat Cards
        grid.add(createStatCard("Total Users", "14,592", "+5.4%"));
        grid.add(createStatCard("Active Sessions", "3,211", "+1.2%"));
        grid.add(createStatCard("Revenue", "$42,000", "+12.5%"));
        grid.add(createStatCard("Conversion Rate", "4.2%", "-0.5%"));

        // Large Content Areas
        Div chartWidget = createWidget("Traffic Overview");
        chartWidget.addClassName("span-2");
        
        Div recentActivityWidget = createWidget("Recent Activity");

        grid.add(chartWidget, recentActivityWidget);

        add(grid);
    }

    private Div createStatCard(String label, String value, String trend) {
        Div card = new Div();
        card.addClassName("stat-card");

        Div labelDiv = new Div();
        labelDiv.setText(label);
        labelDiv.addClassName("stat-card__label");

        Div valueDiv = new Div();
        valueDiv.setText(value);
        valueDiv.addClassName("stat-card__value");

        Div trendDiv = new Div();
        trendDiv.setText(trend);
        trendDiv.addClassName("stat-card__trend");
        if (trend.startsWith("+")) {
            trendDiv.addClassName("trend-positive");
        } else {
            trendDiv.addClassName("trend-negative");
        }

        card.add(labelDiv, valueDiv, trendDiv);
        return card;
    }

    private Div createWidget(String title) {
        Div widget = new Div();
        widget.addClassName("widget-card");

        H3 widgetTitle = new H3(title);
        widgetTitle.addClassName("widget-card__title");
        
        Paragraph content = new Paragraph("Widget content placeholder.");
        content.addClassName("widget-card__content");

        widget.add(widgetTitle, content);
        return widget;
    }
}

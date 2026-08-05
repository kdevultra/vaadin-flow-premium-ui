package com.example.application.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.theme.lumo.LumoUtility;

@CssImport("./styles/sidebar-layout.css")
public class SidebarLayout extends AppLayout {

    public SidebarLayout() {
        setPrimarySection(Section.DRAWER);
        createHeader();
        createDrawer();
    }

    private void createHeader() {
        DrawerToggle toggle = new DrawerToggle();
        toggle.addClassNames("view-toggle");
        
        H1 viewTitle = new H1("Premium App");
        viewTitle.addClassNames(LumoUtility.FontSize.LARGE, LumoUtility.Margin.NONE);
        
        Avatar avatar = new Avatar("Jane Doe");
        avatar.addClassNames(LumoUtility.Margin.Right.MEDIUM);
        
        HorizontalLayout header = new HorizontalLayout(toggle, viewTitle, avatar);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.expand(viewTitle);
        header.setWidthFull();
        header.addClassNames("navbar-layout");

        addToNavbar(header);
    }

    private void createDrawer() {
        Header drawerHeader = new Header();
        H1 appName = new H1("ACME Corp");
        appName.addClassNames("drawer-title");
        drawerHeader.add(appName);

        SideNav nav = new SideNav();
        
        SideNavItem dashboardItem = new SideNavItem("Dashboard", DashboardLayout.class);
        // Assuming Vaadin icons are available: dashboardItem.setPrefixComponent(new Icon(VaadinIcon.DASHBOARD));
        nav.addItem(dashboardItem);
        
        SideNavItem settingsItem = new SideNavItem("Settings");
        // settingsItem.setPrefixComponent(new Icon(VaadinIcon.COG));
        
        SideNavItem profileItem = new SideNavItem("Profile", "profile");
        SideNavItem billingItem = new SideNavItem("Billing", "billing");
        settingsItem.addItem(profileItem, billingItem);
        
        nav.addItem(settingsItem);

        Scroller scroller = new Scroller(nav);
        scroller.setClassName("drawer-scroller");
        
        addToDrawer(drawerHeader, scroller);
    }
}

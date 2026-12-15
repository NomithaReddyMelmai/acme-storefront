package com.acme.storefront.web;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.acme.storefront.db.Database;

/** Prepares the database when the application starts. */
public class StartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        try {
            // Checkout writes invoices, so billing's tables must exist even if billing never ran.
            Database.initialise("/billing-schema.sql");
            Database.initialise("/storefront-schema.sql");
        } catch (Exception e) {
            throw new IllegalStateException("Could not prepare the database", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
    }
}

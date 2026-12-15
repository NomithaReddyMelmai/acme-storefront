package com.acme.storefront.db;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.h2.tools.RunScript;

/** Connections to the database that the storefront and billing share. */
public final class Database {

    private static final String DEFAULT_URL = "jdbc:h2:file:~/.acme-demo/acme;AUTO_SERVER=TRUE;DB_CLOSE_DELAY=-1";

    private Database() {
    }

    public static Connection connect() throws SQLException {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("H2 driver is missing", e);
        }
        return DriverManager.getConnection(System.getProperty("acme.db.url", DEFAULT_URL), "sa", "");
    }

    /** Creates this application's tables when they do not exist yet. */
    public static void initialise(String script) throws SQLException, IOException {
        try (InputStream in = Database.class.getResourceAsStream(script);
             Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8);
             Connection connection = connect()) {
            RunScript.execute(connection, reader);
        }
    }
}

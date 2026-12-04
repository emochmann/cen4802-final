package org.example;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateManager {

    private static final SessionFactory sessionFactory =
            buildSessionFactory();

    private static SessionFactory buildSessionFactory() {

        Configuration configuration = new Configuration().configure();

        // Read database settings from environment variables
        configuration.setProperty(
                "hibernate.connection.url",
                getRequiredEnv("DB_URL")
        );

        configuration.setProperty(
                "hibernate.connection.username",
                getRequiredEnv("DB_USERNAME")
        );

        configuration.setProperty(
                "hibernate.connection.password",
                getRequiredEnv("DB_PASSWORD")
        );

        return configuration.buildSessionFactory();
    }

    private static String getRequiredEnv(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing environment variable: " + name
            );
        }

        return value;
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
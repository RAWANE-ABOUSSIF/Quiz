package com.gestionquiz.utils;

import java.util.Properties;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            Properties dbProps = ConfigLoader.loadProperties("config.properties");

            Configuration configuration = new Configuration();

            configuration.setProperty("hibernate.connection.driver_class", dbProps.getProperty("db.driver"));
            configuration.setProperty("hibernate.connection.url", dbProps.getProperty("db.url"));
            configuration.setProperty("hibernate.connection.username", dbProps.getProperty("db.username"));
            configuration.setProperty("hibernate.connection.password", dbProps.getProperty("db.password"));

            configuration.setProperty("hibernate.dialect", dbProps.getProperty("hibernate.dialect"));
            configuration.setProperty("hibernate.show_sql", dbProps.getProperty("hibernate.show_sql"));
            configuration.setProperty("hibernate.format_sql", dbProps.getProperty("hibernate.format_sql"));
            configuration.setProperty("hibernate.hbm2ddl.auto", dbProps.getProperty("hibernate.hbm2ddl.auto"));

            // ⬇️ Les entités seront ajoutées ici
            configuration.addAnnotatedClass(com.gestionquiz.models.Utilisateur.class);
            configuration.addAnnotatedClass(com.gestionquiz.models.Question.class);
            configuration.addAnnotatedClass(com.gestionquiz.models.Proposition.class);
            configuration.addAnnotatedClass(com.gestionquiz.models.Quiz.class);
            configuration.addAnnotatedClass(com.gestionquiz.models.Resultat.class);
            configuration.addAnnotatedClass(com.gestionquiz.models.Option.class);

            ServiceRegistry serviceRegistry =
                    new StandardServiceRegistryBuilder()
                            .applySettings(configuration.getProperties())
                            .build();

            sessionFactory = configuration.buildSessionFactory(serviceRegistry);

        } catch (Exception e) {
            System.err.println("❌ Erreur Hibernate : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}

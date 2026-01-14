package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.io.File;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Hoca dosyayı proje ana dizininde istediği için:
            // "hibernate.cfg.xml" dosyasını proje kök dizininden okuyoruz.
            File configFile = new File("hibernate.cfg.xml");

            return new Configuration().configure(configFile).buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("Session Factory oluşturulamadı: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
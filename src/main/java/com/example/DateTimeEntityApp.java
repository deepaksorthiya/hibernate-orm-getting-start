package com.example;

import com.example.hbutil.Database;
import com.example.hbutil.HibernateUtil;
import com.example.model.DateTimeEntity;
import org.hibernate.SessionFactory;

import java.time.*;
import java.util.Date;
import java.util.TimeZone;

public class DateTimeEntityApp {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory(new Class[]{DateTimeEntity.class}, Database.H2);
            sessionFactory.inTransaction(session -> {
                session.persist(new DateTimeEntity(
                        Instant.now(),
                        LocalDate.now(),
                        LocalTime.now(),
                        LocalDateTime.now(),
                        OffsetDateTime.now(),
                        OffsetTime.now(),
                        ZonedDateTime.now(),
                        new Date()
                ));
            });

            sessionFactory.inTransaction(session -> {
                DateTimeEntity dateTimeEntity = session.find(DateTimeEntity.class, 1);
                System.out.println("dateTimeEntity = " + dateTimeEntity);
                session.remove(dateTimeEntity);
            });

        } finally {
            HibernateUtil.shutdown();
        }

    }
}

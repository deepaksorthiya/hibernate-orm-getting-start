package com.example;

import com.example.hbutil.Database;
import com.example.hbutil.HibernateUtil;
import com.example.model.DateTimeEntity;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.Date;
import java.util.TimeZone;

class DateTimeEntityTest {

    private static SessionFactory sessionFactory;


    @BeforeAll
    static void setUp() {
        sessionFactory = HibernateUtil.getSessionFactory(new Class[]{DateTimeEntity.class}, Database.H2);
    }

    @AfterAll
    static void tearDown() {
        HibernateUtil.shutdown();
    }

    @Test
    void test() {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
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

    }
}
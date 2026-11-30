package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.SoftDelete;

import java.time.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "date_time_entities")
@SoftDelete
public class DateTimeEntity {

    @Id
    @GeneratedValue
    private Long id;

    private Instant instant;
    private LocalDate localDate;
    private LocalTime localTime;
    ;
    private LocalDateTime localDateTime;
    private OffsetDateTime offsetDateTime;
    private OffsetTime offsetTime;
    private ZonedDateTime zonedDateTime;
    private Date date;

    public DateTimeEntity(Instant instant, LocalDate localDate, LocalTime localTime, LocalDateTime localDateTime, OffsetDateTime offsetDateTime, OffsetTime offsetTime, ZonedDateTime zonedDateTime, Date date) {
        this.instant = instant;
        this.localDate = localDate;
        this.localTime = localTime;
        this.localDateTime = localDateTime;
        this.offsetDateTime = offsetDateTime;
        this.offsetTime = offsetTime;
        this.zonedDateTime = zonedDateTime;
        this.date = date;
    }
}

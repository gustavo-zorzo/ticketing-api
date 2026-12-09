package com.xzcoding.ticketing_api.event;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private String description;

    @Column(nullable = false)
    private String venue;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Instant startsAt;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EventStatusEnum status;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    public Event(String name, String description, String venue, String city, Instant startsAt) {
        this.name = name;
        this.description = description;
        this.venue = venue;
        this.city = city;
        this.startsAt = startsAt;
        this.status = EventStatusEnum.DRAFT;
    }

    public Event(String name, String venue, String city, Instant startsAt) {
        this.name = name;
        this.description = null;
        this.venue = venue;
        this.city = city;
        this.startsAt = startsAt;
        this.status = EventStatusEnum.DRAFT;
    }

}

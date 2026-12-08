package com.xzcoding.ticketing_api.event;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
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

    protected Event() {
    }

    public Event(String name, String description, String venue, String city, Instant startsAt) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.description = description;
        this.venue = venue;
        this.city = city;
        this.startsAt = startsAt;
    }

    public Event(String name, String venue, String city, Instant startsAt) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.description = null;
        this.venue = venue;
        this.city = city;
        this.startsAt = startsAt;
    }

}

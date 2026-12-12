package com.springboot.tickets.events;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(nullable = false)
    String name;

    @ManyToOne(optional = false)
    @JoinColumn(name = "organiser_id", referencedColumnName = "id", nullable = false)
    Organiser organiser;

    @ManyToOne(optional = false)
    @JoinColumn(name = "venue_id", referencedColumnName = "id", nullable = false)
    Venue venue;

    @Column
    LocalDate startDate;

    @Column
    LocalDate endDate;
}

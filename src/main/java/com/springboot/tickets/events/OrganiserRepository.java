package com.springboot.tickets.events;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface OrganiserRepository extends JpaRepository<Organiser, Integer> {

//    private final List<Organiser> organisers = List.of(
//            new Organiser(101, "Globomantics", "Globomantics Technology Corporation"),
//            new Organiser(102, "Carved Rock", "Carved Rock Sports Equipment"));

//    public List<Organiser> findAll() {
//        return organisers;
//    }
}

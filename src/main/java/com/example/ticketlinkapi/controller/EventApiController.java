package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** イベント一覧API */
@RestController
@RequestMapping("/api/events")
public class EventApiController {
    private final EventService eventService;

    public EventApiController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<Event>> findAllEvents() {
        List<Event> events = eventService.findAll();

        return ResponseEntity.ok(events);
    }
}

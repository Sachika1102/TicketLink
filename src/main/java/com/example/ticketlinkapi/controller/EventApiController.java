package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** イベント一覧API */
@RestController
@RequestMapping("/api/events")
public class EventApiController {
    private final EventService eventService;

    public EventApiController(EventService eventService) {
        this.eventService = eventService;
    }

    /** イベント一覧・検索 */
    @GetMapping
    public ResponseEntity<List<Event>> findAllEvents(@RequestParam(required = false) String keyword,
                                                     @RequestParam(required = false) String genre) {
        List<Event> events = eventService.searchEvents(keyword, genre);

        return ResponseEntity.ok(events);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<Event> findEventById(@PathVariable Long eventId) {
        Event event = eventService.findById(eventId);

        if (event == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(event);
    }
}

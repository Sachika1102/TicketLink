package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.entity.Performance;
import com.example.ticketlinkapi.service.EventService;
import com.example.ticketlinkapi.service.PerformanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** イベント情報API */
@RestController
@RequestMapping("/api/events")
public class EventApiController {
    private final EventService eventService;
    private final PerformanceService performanceService;

    public EventApiController(EventService eventService, PerformanceService performanceService) {
        this.eventService = eventService;
        this.performanceService = performanceService;
    }

    /** イベント一覧・検索 */
    @GetMapping
    public ResponseEntity<List<Event>> findAllEvents(@RequestParam(required = false) String keyword,
                                                     @RequestParam(required = false) String genre) {
        List<Event> events = eventService.searchEvents(keyword, genre);

        return ResponseEntity.ok(events);
    }

    /** イベント詳細取得 */
    @GetMapping("/{eventId}")
    public ResponseEntity<Event> findEventById(@PathVariable Long eventId) {
        Event event = eventService.findById(eventId);

        if (event == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(event);
    }

    /** イベントに紐づく公演一覧を取得 */
    @GetMapping("/{eventId}/performances")
    public ResponseEntity<List<Performance>> findPerformancesByEventId(
            @PathVariable Long eventId) {

        // イベントが存在するか確認
        Event event = eventService.findById(eventId);

        if (event == null) {
            return ResponseEntity.notFound().build();
        }

        // 公演一覧を取得
        List<Performance> performances = performanceService.findByEventId(eventId);

        return ResponseEntity.ok(performances);
    }
}

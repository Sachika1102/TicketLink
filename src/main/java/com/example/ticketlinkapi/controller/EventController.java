package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** イベント一覧画面 */
@Controller
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/events")
    public String getEvents(Model model) {
        model.addAttribute("events", eventService.findAll());

        return "events/list";
    }
}

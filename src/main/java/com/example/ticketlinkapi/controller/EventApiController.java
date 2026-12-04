package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.dto.request.response.EventResponse;
import com.example.ticketlinkapi.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventApiController {

    private final EventService eventService;

    //イベント一覧API
    @GetMapping
    public List<EventResponse> getEvents() {
        return eventService.getEventList();
    }
}

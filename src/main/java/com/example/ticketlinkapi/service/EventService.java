package com.example.ticketlinkapi.service;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    //イベント一覧画面
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

}

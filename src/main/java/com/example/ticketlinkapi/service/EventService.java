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

    /** イベント一覧を取得 */
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    /** イベントを検索 */
    public List<Event> searchEvents(String keyword, String genre) {
        return eventRepository.searchEvents(keyword, genre);
    }

    /** イベント詳細を取得 */
    public Event findById(long eventId) {
        return eventRepository.findById(eventId);
    }

}

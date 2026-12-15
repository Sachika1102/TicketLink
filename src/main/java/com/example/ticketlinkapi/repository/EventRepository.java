package com.example.ticketlinkapi.repository;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.mapper.EventMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * イベント情報Repository
 */
@Repository
public class EventRepository {
    private final EventMapper eventMapper;

    public EventRepository(EventMapper eventMapper) {
        this.eventMapper = eventMapper;
    }

    /** イベント一覧を取得 */
    public List<Event> findAll() {
        return eventMapper.findAll();
    }

    /** イベントを検索 */
    public List<Event> searchEvents(String keyword, String genre) {
        return eventMapper.searchEvents(keyword, genre);
    }

    /** イベント詳細を取得 */
    public Event findById(Long eventId) {
        return eventMapper.findById(eventId);
    }
}

package com.example.ticketlinkapi.repository;

import com.example.ticketlinkapi.entity.Event;
import com.example.ticketlinkapi.mapper.EventMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * イベント情報Repository
 */
@Repository
@RequiredArgsConstructor
public class EventRepository {

    private final EventMapper eventMapper;

    /**
     * イベント一覧を取得
     */
    public List<Event> findAll() {
        return eventMapper.findAll();
    }
}

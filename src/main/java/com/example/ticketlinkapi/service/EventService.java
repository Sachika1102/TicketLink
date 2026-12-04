package com.example.ticketlinkapi.service;

import com.example.ticketlinkapi.dto.request.response.EventResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {


    //イベント一覧画面
    public List<EventResponse> getEvents() {
        return getEvents();
    }

    //イベント一覧API
    public List<EventResponse> getEventList() {
        return List.of();
    }

}

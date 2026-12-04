package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** イベント一覧画面 */
@Controller
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    //イベント一覧画面
    @GetMapping("/events")
    public String getEvents(Model model) {
        //イベント一覧を取得
        model.addAttribute("events", eventService.getEvents());
        return "events/list";
    }
}

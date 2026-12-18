package com.example.ticketlinkapi.controller;

import com.example.ticketlinkapi.entity.Performance;
import com.example.ticketlinkapi.service.PerformanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 公演情報API */
@RestController
@RequestMapping("/api/performances")
public class PerformanceApiController {

    private final PerformanceService performanceService;

    public PerformanceApiController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    /** 公演詳細を取得 */
    @GetMapping("/{performanceId}")
    public ResponseEntity<Performance> findById(@PathVariable Long performanceId) {

        // 公演詳細を取得
        Performance performance = performanceService.findById(performanceId);

        // 公演が存在しない場合は404を返す
        if (performance == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(performance);
    }
}

package com.example.ticketlinkapi.service;

import com.example.ticketlinkapi.entity.Performance;
import com.example.ticketlinkapi.repository.PerformanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** 公演情報Service */
@Service
public class PerformanceService {

    private final PerformanceRepository performanceRepository;

    public PerformanceService(PerformanceRepository performanceRepository) {
        this.performanceRepository = performanceRepository;
    }

    /** イベントに紐づく公演一覧を取得 */
    public List<Performance> findByEventId(Long eventId) {
        return performanceRepository.findByEventId(eventId);
    }

    /** 公演詳細を取得 */
    public Performance findById(Long performanceId) {
        return performanceRepository.findById(performanceId);
    }
}

package com.example.ticketlinkapi.repository;

import com.example.ticketlinkapi.entity.Performance;
import com.example.ticketlinkapi.mapper.PerformanceMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/** 公演情報Repository */
@Repository
public class PerformanceRepository {

    private final PerformanceMapper performanceMapper;


    public PerformanceRepository(PerformanceMapper performanceMapper) {
        this.performanceMapper = performanceMapper;
    }

    /** イベントに紐づく公演一覧を取得 */
    public List<Performance> findByEventId(Long eventId) {
        return performanceMapper.findByEventId(eventId);
    }

    /** 公演詳細を取得 */
    public Performance findById(Long performanceId) {
        return performanceMapper.findById(performanceId);
    }
}

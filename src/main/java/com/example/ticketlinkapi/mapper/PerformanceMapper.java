
package com.example.ticketlinkapi.mapper;

import com.example.ticketlinkapi.entity.Performance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/** 公演情報Mapper */
@Mapper
public interface PerformanceMapper {

    /** イベントに紐づく公演一覧を取得 */
    @Select("""
        SELECT
            p.id,
            p.event_id AS eventId,
            p.venue_id AS venueId,
            p.start_at AS startAt,
            p.sale_start_at AS saleStartAt,
            p.price,
            v.name AS venueName,
            v.address AS venueAddress
        FROM performances p
        INNER JOIN venues v
            ON p.venue_id = v.id
        WHERE p.event_id = #{eventId}
        ORDER BY p.start_at ASC
        """)
    List<Performance> findByEventId(@Param("eventId") Long eventId);

    /** 公演詳細を取得 */
    @Select("""
        SELECT
            p.id,
            p.event_id AS eventId,
            p.venue_id AS venueId,
            p.start_at AS startAt,
            p.sale_start_at AS saleStartAt,
            p.price,
            v.name AS venueName,
            v.address AS venueAddress
        FROM performances p
        INNER JOIN venues v
            ON p.venue_id = v.id
        WHERE p.id = #{performanceId}
        """)
    Performance findById(@Param("performanceId") Long performanceId);
}

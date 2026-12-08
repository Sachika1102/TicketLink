package com.example.ticketlinkapi.mapper;

import com.example.ticketlinkapi.entity.Event;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * イベント情報Mapper
 */
@Mapper
public interface EventMapper {
    /** イベント一覧を取得 */
    @Select("""
        SELECT
            id,
            name,
            description,
            genre,
            image_url AS imageUrl,
            created_at AS createdAt,
            updated_at AS updatedAt
        FROM events
        ORDER BY id ASC
        """)
    List<Event> findAll();
}

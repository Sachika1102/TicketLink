package com.example.ticketlinkapi.mapper;

import com.example.ticketlinkapi.entity.Event;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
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

    /** イベントを検索 */
    @Select("""
        <script>
        SELECT
            id,
            name,
            description,
            genre,
            image_url AS imageUrl,
            created_at AS createdAt,
            updated_at AS updatedAt
        FROM events
        <where>
            <if test="keyword != null and keyword != ''">
                AND name LIKE CONCAT('%', #{keyword}, '%')
            </if>
            <if test="genre != null and genre != ''">
                AND genre = #{genre}
            </if>
        </where>
        ORDER BY id ASC
        </script>
        """)
    List<Event> searchEvents(@Param("keyword") String keyword, @Param("genre") String genre);

    /** イベント詳細を取得 */
    @Select("""
        SELECT
            id,
            name,
            description,
            genre,
            image_url AS imageUrl,
            created_at AS createdAt
        FROM events
        WHERE id = #{eventId}
        """)
    Event findById(@Param("eventId") Long eventId);
}

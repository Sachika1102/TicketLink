package com.example.ticketlinkapi.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * イベント情報
 */
@Getter
@Setter
public class Event {

    /** イベントID */
    private Long id;

    /** イベント名 */
    private String name;

    /** イベント説明 */
    private String description;

    /** ジャンル */
    private String genre;

    /** イベント画像URL */
    private String imageUrl;

    /** 登録日時 */
    private LocalDateTime createdAt;

    /** 更新日時 */
    private LocalDateTime updatedAt;

}

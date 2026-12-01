package com.example.ticketlinkapi.dto.request.response;

import lombok.Getter;
import lombok.Setter;

/** APIで返すデータ */
@Getter
@Setter
public class EventResponse {

    /** イベントID */
    private long id;

    /** イベント名 */
    private String name;

    /** イベント説明 */
    private String description;

    /** ジャンル */
    private String genre;

    /** イベント画像URL */
    private String imageUrl;

    /** 開催会場 */
    private String venuename;
}

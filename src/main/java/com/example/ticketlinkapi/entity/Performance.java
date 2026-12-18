package com.example.ticketlinkapi.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/** 公演情報 */
@Getter
@Setter
public class Performance {

    /** 公演ID */
    private Long id;

    /** イベントID */
    private Long eventId;

    /** 会場ID */
    private Long venueId;

    /** 公演日時 */
    private LocalDateTime startAt;

    /** チケット販売開始日時 */
    private LocalDateTime saleStartAt;

    /** チケット料金 */
    private Integer price;

    /** 会場名 */
    private String venueName;

    /** 会場住所 */
    private String venueAddress;
}

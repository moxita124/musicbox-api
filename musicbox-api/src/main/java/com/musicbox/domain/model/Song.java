package com.musicbox.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Song {

    private Long id;
    private String title;
    private String artist;
    private String album;
    private Integer durationInSeconds;

}

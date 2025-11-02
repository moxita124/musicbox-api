package com.musicbox.domain.model;

import com.musicbox.domain.model.Song;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.repository.query.Param;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Playlist {
    private Long id;
    private String name;
    private List<Song> songs = new ArrayList<>();

     @param
    public void addSong(Song song) {
        if (!this.songs.contains(song)){
            this.songs.add(song);
        }
    }
     @param
     public void removeSong(Song song){
        this.songs.remove(song);
     }


}

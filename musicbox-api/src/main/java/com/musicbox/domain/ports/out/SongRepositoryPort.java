package com.musicbox.domain.ports.out;

import com.musicbox.domain.model.Song;
import java.util.List;

public interface SongRepositoryPort {

    List<Song> findAll();

}
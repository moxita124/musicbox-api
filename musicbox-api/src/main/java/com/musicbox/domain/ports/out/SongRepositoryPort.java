package com.musicbox.domain.ports.out;

import com.musicbox.domain.model.Song;
import java.util.List;
import java.util.Optional;

public interface SongRepositoryPort {
    List<Song> findAll();
    Optional<Song> findById(Long id);
}
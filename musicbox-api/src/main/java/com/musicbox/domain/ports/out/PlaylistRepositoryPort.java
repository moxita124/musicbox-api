package com.musicbox.domain.ports.out;

import com.musicbox.domain.model.Playlist;
import java.util.List;
import java.util.Optional;

public interface PlaylistRepositoryPort {
    Playlist save(Playlist playlist);
    List<Playlist> findAll();
    Optional<Playlist> findById(Long id);
}
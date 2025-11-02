package com.musicbox.domain.ports.out;

import com.musicbox.domain.model.Playlist;

public interface PlaylistRepositoryPort {

    Playlist save(Playlist playlist);

}
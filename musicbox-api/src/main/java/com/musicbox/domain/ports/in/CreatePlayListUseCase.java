package com.musicbox.domain.ports.in;

import com.musicbox.domain.model.Playlist;

public interface CreatePlaylistUseCase {
    Playlist createPlaylist(String name);

}

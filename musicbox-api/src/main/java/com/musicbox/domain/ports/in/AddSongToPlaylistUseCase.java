package com.musicbox.domain.ports.in;

import com.musicbox.domain.model.Playlist;

public interface AddSongToPlaylistUseCase {
    Playlist addSongToPlaylist(Long playlistId, Long songId);
}

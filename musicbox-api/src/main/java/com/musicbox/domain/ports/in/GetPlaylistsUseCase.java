package com.musicbox.domain.ports.in;

import com.musicbox.domain.model.Playlist;
import java.util.List;

public interface GetPlaylistsUseCase {

    List<Playlist> getAllPlaylists();
    
}
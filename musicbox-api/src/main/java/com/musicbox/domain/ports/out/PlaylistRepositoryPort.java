package com.musicbox.domain.ports.out;

import com.musicbox.domain.model.Playlist;
import java.util.Optional;

public class PlaylistRepositoryPort {
    Playlist save(Playlist playlist);
}

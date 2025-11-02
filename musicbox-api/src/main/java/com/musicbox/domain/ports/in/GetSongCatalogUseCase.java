package com.musicbox.domain.ports.in;

import com.musicbox.domain.model.Song;
import java.util.List;

public interface GetSongCatalogUseCase {

    List<Song> getSongCatalog();
    
}

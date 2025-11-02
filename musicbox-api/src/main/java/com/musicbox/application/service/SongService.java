package com.musicbox.application.service;

import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.in.GetSongCatalogUseCase;
import com.musicbox.domain.ports.out.SongRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService implements GetSongCatalogUseCase {
    private final SongRepositoryPort songRepositoryPort;
    public SongService(SongRepositoryPort songRepositoryPort) {
        this.songRepositoryPort = songRepositoryPort;
    }

    @Override
    public List<Song> getSongCatalog(){
        return songRepositoryPort.findAll();
    }
    
}

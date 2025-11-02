package com.musicbox.application.service;

import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.in.CreatePlayListUseCase;
import com.musicbox.domain.ports.out.PlaylistRepositoryPort;    
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class PlaylistService implements CreatePlayListUseCase {
    private final PlaylistRepositoryPort playlistRepositoryPort;

    public PlaylistService(PlaylistRepositoryPort playlistRepositoryPort) {
        this.playlistRepositoryPort = playlistRepositoryPort;
    }

    @Override
    public Playlist createPlaylist(String name) {
        Playlist newPlaylist = new Playlist();
        newPlaylist.setName(name);
        newPlaylist.setSongs(new ArrayList<>());
        return playlistRepositoryPort.save(newPlaylist);
    }
    
}

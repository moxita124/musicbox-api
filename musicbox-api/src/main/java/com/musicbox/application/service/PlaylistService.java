package com.musicbox.application.service;

import com.musicbox.domain.exception.PlaylistNotFoundException;
import com.musicbox.domain.exception.SongNotFoundException;
import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.in.AddSongToPlaylistUseCase;
import com.musicbox.domain.ports.in.CreatePlaylistUseCase;
import com.musicbox.domain.ports.in.GetPlaylistsUseCase;
import com.musicbox.domain.ports.out.PlaylistRepositoryPort;
import com.musicbox.domain.ports.out.SongRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService implements CreatePlaylistUseCase, GetPlaylistsUseCase, AddSongToPlaylistUseCase {

    private final PlaylistRepositoryPort playlistRepositoryPort;
    private final SongRepositoryPort songRepositoryPort;

    public PlaylistService(PlaylistRepositoryPort playlistRepositoryPort, SongRepositoryPort songRepositoryPort) {
        this.playlistRepositoryPort = playlistRepositoryPort;
        this.songRepositoryPort = songRepositoryPort;
    }

    @Override
    public Playlist createPlaylist(String name) {
        Playlist newPlaylist = new Playlist();
        newPlaylist.setName(name);
        return playlistRepositoryPort.save(newPlaylist);
    }

    @Override
    public List<Playlist> getAllPlaylists() {
        return playlistRepositoryPort.findAll();
    }

    @Override
    public Playlist addSongToPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepositoryPort.findById(playlistId)
                .orElseThrow(() -> new PlaylistNotFoundException("Playlist not found"));

        Song song = songRepositoryPort.findById(songId)
                .orElseThrow(() -> new SongNotFoundException("Song not found"));

        playlist.addSong(song);

        return playlistRepositoryPort.save(playlist);
    }
}
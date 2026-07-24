package com.musicbox.application.service;

import com.musicbox.domain.exception.PlaylistNotFoundException;
import com.musicbox.domain.exception.SongNotFoundException;
import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.out.PlaylistRepositoryPort;
import com.musicbox.domain.ports.out.SongRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlaylistServiceTest {

    @Mock
    private PlaylistRepositoryPort playlistRepositoryPort;

    @Mock
    private SongRepositoryPort songRepositoryPort;

    @InjectMocks
    private PlaylistService playlistService;

    @Test
    void shouldCreatePlaylistSuccessfully() {
        Playlist mockPlaylist = new Playlist();
        mockPlaylist.setName("Rock");
        when(playlistRepositoryPort.save(any(Playlist.class))).thenReturn(mockPlaylist);

        Playlist created = playlistService.createPlaylist("Rock");

        assertNotNull(created);
        assertEquals("Rock", created.getName());
        verify(playlistRepositoryPort, times(1)).save(any(Playlist.class));
    }

    @Test
    void shouldReturnAllPlaylists() {
        Playlist p1 = new Playlist();
        p1.setName("Rock");
        Playlist p2 = new Playlist();
        p2.setName("Pop");
        when(playlistRepositoryPort.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Playlist> result = playlistService.getAllPlaylists();

        assertEquals(2, result.size());
        assertEquals("Rock", result.get(0).getName());
        verify(playlistRepositoryPort, times(1)).findAll();
    }

    @Test
    void shouldAddSongToPlaylistSuccessfully() {
        Playlist playlist = new Playlist();
        playlist.setId(1L);
        playlist.setName("Rock");

        Song song = new Song(10L, "Back in Black", "AC/DC", "Album", 200);

        when(playlistRepositoryPort.findById(1L)).thenReturn(Optional.of(playlist));
        when(songRepositoryPort.findById(10L)).thenReturn(Optional.of(song));
        when(playlistRepositoryPort.save(any(Playlist.class))).thenReturn(playlist);

        Playlist updated = playlistService.addSongToPlaylist(1L, 10L);

        assertNotNull(updated);
        assertTrue(updated.getSongs().contains(song));
        verify(playlistRepositoryPort, times(1)).findById(1L);
        verify(songRepositoryPort, times(1)).findById(10L);
        verify(playlistRepositoryPort, times(1)).save(playlist);
    }

    @Test
    void shouldThrowExceptionWhenPlaylistNotFound() {
        when(playlistRepositoryPort.findById(1L)).thenReturn(Optional.empty());

        assertThrows(PlaylistNotFoundException.class, () -> playlistService.addSongToPlaylist(1L, 10L));
        verify(playlistRepositoryPort, times(1)).findById(1L);
        verify(songRepositoryPort, never()).findById(anyLong());
        verify(playlistRepositoryPort, never()).save(any(Playlist.class));
    }

    @Test
    void shouldThrowExceptionWhenSongNotFound() {
        Playlist playlist = new Playlist();
        playlist.setId(1L);

        when(playlistRepositoryPort.findById(1L)).thenReturn(Optional.of(playlist));
        when(songRepositoryPort.findById(10L)).thenReturn(Optional.empty());

        assertThrows(SongNotFoundException.class, () -> playlistService.addSongToPlaylist(1L, 10L));
        verify(playlistRepositoryPort, times(1)).findById(1L);
        verify(songRepositoryPort, times(1)).findById(10L);
        verify(playlistRepositoryPort, never()).save(any(Playlist.class));
    }
}

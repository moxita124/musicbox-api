package com.musicbox.application.service;

import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.out.SongRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SongServiceTest {

    @Mock
    private SongRepositoryPort songRepositoryPort;

    @InjectMocks
    private SongService songService;

    @Test
    void shouldReturnSongCatalog() {
        Song song1 = new Song(1L, "Title 1", "Artist 1", "Album 1", 180);
        Song song2 = new Song(2L, "Title 2", "Artist 2", "Album 2", 200);
        List<Song> mockCatalog = Arrays.asList(song1, song2);

        when(songRepositoryPort.findAll()).thenReturn(mockCatalog);

        List<Song> catalog = songService.getSongCatalog();

        assertNotNull(catalog);
        assertEquals(2, catalog.size());
        assertEquals("Title 1", catalog.get(0).getTitle());
        verify(songRepositoryPort, times(1)).findAll();
    }
}

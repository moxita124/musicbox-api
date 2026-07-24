package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.in.GetSongCatalogUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SongController.class)
class SongControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GetSongCatalogUseCase getSongCatalogUseCase;

    @Test
    void shouldReturnSongs() throws Exception {
        Song song = new Song(1L, "Title", "Artist", "Album", 180);
        when(getSongCatalogUseCase.getSongCatalog()).thenReturn(Arrays.asList(song));

        mockMvc.perform(get("/api/songs")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Title"))
                .andExpect(jsonPath("$[0].artist").value("Artist"));
    }
}

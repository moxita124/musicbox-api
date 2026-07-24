package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.exception.PlaylistNotFoundException;
import com.musicbox.domain.exception.SongNotFoundException;
import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.in.AddSongToPlaylistUseCase;
import com.musicbox.domain.ports.in.CreatePlaylistUseCase;
import com.musicbox.domain.ports.in.GetPlaylistsUseCase;
import com.musicbox.infrastructure.adapter.in.web.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PlaylistController.class)
@Import(GlobalExceptionHandler.class)
class PlaylistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreatePlaylistUseCase createPlaylistUseCase;

    @MockitoBean
    private GetPlaylistsUseCase getPlaylistsUseCase;

    @MockitoBean
    private AddSongToPlaylistUseCase addSongToPlaylistUseCase;

    @Test
    void shouldCreatePlaylistWithStatus201() throws Exception {
        Playlist playlist = new Playlist();
        playlist.setId(1L);
        playlist.setName("Jazz Mix");

        when(createPlaylistUseCase.createPlaylist("Jazz Mix")).thenReturn(playlist);

        mockMvc.perform(post("/api/playlists")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Jazz Mix\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Jazz Mix"));
    }

    @Test
    void shouldReturnBadRequestWhenNameIsBlank() throws Exception {
        mockMvc.perform(post("/api/playlists")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("name: must not be blank"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.path").value("/api/playlists"));
    }

    @Test
    void shouldReturnAllPlaylists() throws Exception {
        Playlist p1 = new Playlist();
        p1.setId(1L);
        p1.setName("Jazz Mix");
        Playlist p2 = new Playlist();
        p2.setId(2L);
        p2.setName("Rock classics");

        when(getPlaylistsUseCase.getAllPlaylists()).thenReturn(Arrays.asList(p1, p2));

        mockMvc.perform(get("/api/playlists")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Jazz Mix"))
                .andExpect(jsonPath("$[1].name").value("Rock classics"));
    }

    @Test
    void shouldAddSongToPlaylistAndReturnOk() throws Exception {
        Playlist playlist = new Playlist();
        playlist.setId(1L);
        playlist.setName("Jazz Mix");

        when(addSongToPlaylistUseCase.addSongToPlaylist(1L, 10L)).thenReturn(playlist);

        mockMvc.perform(post("/api/playlists/1/songs/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jazz Mix"));
    }

    @Test
    void shouldReturnNotFoundWhenAddingSongToNonExistentPlaylist() throws Exception {
        when(addSongToPlaylistUseCase.addSongToPlaylist(1L, 10L))
                .thenThrow(new PlaylistNotFoundException("Playlist not found"));

        mockMvc.perform(post("/api/playlists/1/songs/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Playlist not found"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.path").value("/api/playlists/1/songs/10"));
    }

    @Test
    void shouldReturnNotFoundWhenAddingNonExistentSongToPlaylist() throws Exception {
        when(addSongToPlaylistUseCase.addSongToPlaylist(1L, 10L))
                .thenThrow(new SongNotFoundException("Song not found"));

        mockMvc.perform(post("/api/playlists/1/songs/10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Song not found"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.path").value("/api/playlists/1/songs/10"));
    }
}

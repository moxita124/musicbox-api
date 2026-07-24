package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.in.AddSongToPlaylistUseCase;
import com.musicbox.domain.ports.in.CreatePlaylistUseCase;
import com.musicbox.domain.ports.in.GetPlaylistsUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@CrossOrigin(origins = "http://localhost:5173")
public class PlaylistController {

    private final CreatePlaylistUseCase createPlaylistUseCase;
    private final GetPlaylistsUseCase getPlaylistsUseCase;
    private final AddSongToPlaylistUseCase addSongToPlaylistUseCase;

    public PlaylistController(CreatePlaylistUseCase createPlaylistUseCase, 
                              GetPlaylistsUseCase getPlaylistsUseCase,
                              AddSongToPlaylistUseCase addSongToPlaylistUseCase) {
        this.createPlaylistUseCase = createPlaylistUseCase;
        this.getPlaylistsUseCase = getPlaylistsUseCase;
        this.addSongToPlaylistUseCase = addSongToPlaylistUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Playlist createPlaylist(@Valid @RequestBody CreatePlaylistRequest request) {
        return createPlaylistUseCase.createPlaylist(request.name());
    }

    @GetMapping
    public List<Playlist> getAllPlaylists() {
        return getPlaylistsUseCase.getAllPlaylists();
    }

    @PostMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<Playlist> addSongToPlaylist(
            @PathVariable Long playlistId, 
            @PathVariable Long songId) {
        Playlist updatedPlaylist = addSongToPlaylistUseCase.addSongToPlaylist(playlistId, songId);
        return ResponseEntity.ok(updatedPlaylist);
    }

    record CreatePlaylistRequest(@NotBlank String name) {}
}
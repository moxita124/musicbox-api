package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.in.AddSongToPlaylistUseCase;
import com.musicbox.domain.ports.in.CreatePlaylistUseCase;
import com.musicbox.domain.ports.in.GetPlaylistsUseCase;
import lombok.Data;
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
    public Playlist createPlaylist(@RequestBody CreatePlaylistRequest request) {
        return createPlaylistUseCase.createPlaylist(request.getName());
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


    @Data
    static class CreatePlaylistRequest {
        private String name;
    }
}
package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.in.CreatePlaylistUseCase;
import lombok.Data;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/playlists")
@CrossOrigin(origins = "http://localhost:5173")
public class PlaylistController {

    private final CreatePlaylistUseCase createPlaylistUseCase;

    public PlaylistController(CreatePlaylistUseCase createPlaylistUseCase) {
        this.createPlaylistUseCase = createPlaylistUseCase;
    }

    @PostMapping
    public Playlist createPlaylist(@RequestBody CreatePlaylistRequest request) {
        return createPlaylistUseCase.createPlaylist(request.getName());
    }

    @Data
    static class CreatePlaylistRequest {
        private String name;
    }
}
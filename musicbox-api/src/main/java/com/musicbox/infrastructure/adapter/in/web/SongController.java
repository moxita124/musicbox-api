package com.musicbox.infrastructure.adapter.in.web;

import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.in.GetSongCatalogUseCase;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin(origins = "http://localhost:5173") 
public class SongController {

    private final GetSongCatalogUseCase getSongCatalogUseCase;

    public SongController(GetSongCatalogUseCase getSongCatalogUseCase) {
        this.getSongCatalogUseCase = getSongCatalogUseCase;
    }

    @GetMapping
    public List<Song> getSongCatalog() {
        return getSongCatalogUseCase.getSongCatalog();
    }
}
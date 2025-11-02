package com.musicbox.infrastructure.adapter.out.persistence;

import com.musicbox.domain.model.Playlist;
import com.musicbox.domain.ports.out.PlaylistRepositoryPort;
import com.musicbox.infrastructure.adapter.out.persistence.entity.PlaylistEntity;
import com.musicbox.infrastructure.adapter.out.persistence.mapper.PlaylistMapper;
import com.musicbox.infrastructure.adapter.out.persistence.repository.SpringDataPlaylistRepository;
import org.springframework.stereotype.Component;

@Component
public class PlaylistRepositoryAdapter implements PlaylistRepositoryPort {
    private final SpringDataPlaylistRepository jpaRepository;

    public PlaylistRepositoryAdapter(SpringDataPlaylistRepository JpaRepository){
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Playlist save(Playlist playlist){
        PlaylistEntity entityToSave = PlaylistMapper.toEntity(playlist);
        PlaylistEntity savedEntity = jpaRepository.save(entityToSave);
        return PlaylistMapper.toDomain(savedEntity)
        
    }
    
}

package com.musicbox.infrastructure.adapter.out.persistence.mapper;

import com.musicbox.domain.model.Playlist;
import com.musicbox.infrastructure.adapter.out.persistence.entity.PlaylistEntity;
import com.musicbox.infrastructure.adapter.out.persistence.entity.SongEntity;
import java.util.ArrayList;
import java.util.List;
import static com.musicbox.infrastructure.adapter.out.persistence.mapper.SongMapper.toDomainList;
import static com.musicbox.infrastructure.adapter.out.persistence.mapper.SongMapper.toEntityList; // Necesitamos este import

public class PlaylistMapper {

    public static Playlist toDomain(PlaylistEntity entity) {
        
        List<SongEntity> songs = entity.getSongs() != null ? entity.getSongs() : new ArrayList<>();
        return new Playlist(
            entity.getId(),
            entity.getName(),
            new ArrayList<>(toDomainList(songs))
        );
    }

    public static PlaylistEntity toEntity(Playlist domain) {
        PlaylistEntity entity = new PlaylistEntity(); 
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        
        if (domain.getSongs() != null) {
            entity.setSongs(toEntityList(domain.getSongs()));
        } else {
            entity.setSongs(new ArrayList<>());
        }
        return entity;
    }
}

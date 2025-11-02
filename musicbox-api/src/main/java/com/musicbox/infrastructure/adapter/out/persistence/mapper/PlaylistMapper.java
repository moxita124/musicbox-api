package com.musicbox.infrastructure.adapter.out.persistence.mapper;

import com.musicbox.domain.model.Playlist;
import com.musicbox.infrastructure.adapter.out.persistence.entity.PlaylistEntity;

import jakarta.persistence.ManyToMany;

import java.util.ArrayList;

import org.hibernate.annotations.ManyToAny;

import static com.musicbox.infrastructure.adapter.out.persistence.mapper.SongMapper.toDomainList;  
public class PlaylistMapper {
    public static Playlist toDomain(PlaylistEntity entity){
        return new Playlist(
            entity.getId(),
            entity.getName(),

            new ArrayList<>(toDomainList(entity.getSongs()))
        );
    }

    @ManyToMany
    public static PlaylistEntity toEntity(Playlist domain){
        PlaylistEntity = new PlaylistEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setSongs(new ArrayList<>());
        return entity;
    }
    
}

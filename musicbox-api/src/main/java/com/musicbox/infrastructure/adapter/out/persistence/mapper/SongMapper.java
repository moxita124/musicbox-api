package com.musicbox.infrastructure.adapter.out.persistence.mapper;

import com.musicbox.domain.model.Song;
import com.musicbox.infrastructure.adapter.out.persistence.entity.SongEntity;
import java.util.stream.Collectors;
import java.util.List;

public class SongMapper {
    public static Song toDomain(SongEntity entity){
        return new Song(
                entity.getId(),
                entity.getTitle(),
                entity.getArtist(),
                entity.getAlbum(),
                entity.getDurationInSeconds()
        );
    }
    
    public static SongEntity toEntity(Song domain){
        SongEntity entity = new SongEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setArtist(domain.getArtist());
        entity.setAlbum(domain.getAlbum());
        entity.setDurationInSeconds(domain.getDurationInSeconds());
        return entity;
    }
    
    public static List<Song> toDomainList(List<SongEntity> entities){
        return entities.stream().map(SongMapper::toDomain).collect(Collectors.toList());
    }

    public static List<SongEntity> toEntityList(List<Song> domains) {
        return domains.stream()
            .map(SongMapper::toEntity)
            .collect(Collectors.toList());
    }
}

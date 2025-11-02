package com.musicbox.infrastructure.adapter.out.persistence;

import com.musicbox.domain.model.Song;
import com.musicbox.domain.ports.out.SongRepositoryPort;
import com.musicbox.infrastructure.adapter.out.persistence.entity.SongEntity;
import com.musicbox.infrastructure.adapter.out.persistence.mapper.SongMapper;
import com.musicbox.infrastructure.adapter.out.persistence.repository.SpringDataSongRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class SongRepositoryAdapter implements SongRepositoryPort {
    
    private final SpringDataSongRepository jpaRepository;

    public SongRepositoryAdapter(SpringDataSongRepository jpaRepository){
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Song> findAll(){
        List<SongEntity> entities = jpaRepository.findAll();
        return SongMapper.toDomainList(entities);
    }

    @Override
    public Optional<Song> findById(Long id) {
        return jpaRepository.findById(id)
            .map(SongMapper::toDomain);
    }
}

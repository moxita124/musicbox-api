package com.musicbox.infrastructure.adapter.out.persistence.repository;

import com.musicbox.infrastructure.adapter.out.persistence.entity.PlaylistEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class SpringDataPlaylistRepository extends JpaRepository<PlaylistEntity, Long> {
    
}

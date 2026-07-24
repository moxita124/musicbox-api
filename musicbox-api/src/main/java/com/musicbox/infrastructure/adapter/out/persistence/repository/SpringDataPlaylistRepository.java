package com.musicbox.infrastructure.adapter.out.persistence.repository;

import com.musicbox.infrastructure.adapter.out.persistence.entity.PlaylistEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
import java.util.Optional;

@Repository
public interface SpringDataPlaylistRepository extends JpaRepository<PlaylistEntity, Long> {
    @Override
    @EntityGraph(attributePaths = "songs")
    List<PlaylistEntity> findAll();

    @Override
    @EntityGraph(attributePaths = "songs")
    Optional<PlaylistEntity> findById(Long id);
}

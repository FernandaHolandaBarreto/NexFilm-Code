package com.nexfilm.tela1nexfilm.repositories;

import com.nexfilm.tela1nexfilm.entities.NexFilmTela1;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NexFilmRepository extends JpaRepository<NexFilmTela1, Integer> {
}